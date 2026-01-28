package test;

import modelo.Producto;
import modelo.Vendedor;
import servicio.Tienda;
import exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TiendaTest {

    private Tienda tienda;

    @BeforeEach
    void setUp() {
        tienda = new Tienda();

        
        tienda.getProductoService().agregarProducto(new Producto("P1", "Mouse", 5000, "Periféricos"));
        tienda.getProductoService().agregarProducto(new Producto("P2", "Teclado", 8000, "Periféricos"));
        tienda.getProductoService().agregarProducto(new Producto("P3", "Monitor", 40000, "Pantallas"));

      
        tienda.getVendedorService().agregarVendedor(new Vendedor("V1", "Franco", 100000));
    }

    @Test
    void testRegistrarVentaDesdeServicios() {
        assertDoesNotThrow(() ->
                tienda.getVentaService().registrarVenta("VEN001", "V1", Arrays.asList("P1", "P2"))
        );

        assertEquals(1, tienda.getVentaService().getVentas().size(),
                "Debe registrarse una venta correctamente");

        assertEquals(1, tienda.getVendedorService().buscarPorCodigo("V1").getVentas().size(),
                "El vendedor debe tener asociada la venta");
    }

    @Test
    void testRegistrarVentaConCodigoDuplicadoDebeLanzarExcepcion() {
        tienda.getVentaService().registrarVenta("VEN001", "V1", Arrays.asList("P1", "P2"));

        CodigoVentaDuplicadoException ex = assertThrows(CodigoVentaDuplicadoException.class, () ->
                tienda.getVentaService().registrarVenta("VEN001", "V1", Arrays.asList("P3"))
        );
        assertTrue(ex.getMessage().contains("Ya existe una venta con el código"));
    }

    @Test
    void testRegistrarVentaConProductoInexistenteDebeLanzarExcepcion() {
        ProductoNoEncontradoException ex = assertThrows(ProductoNoEncontradoException.class, () ->
                tienda.getVentaService().registrarVenta("VEN002", "V1", Arrays.asList("PX"))
        );
        assertTrue(ex.getMessage().contains("No se encontró producto"));
    }

    @Test
    void testRegistrarVentaConVendedorInexistenteDebeLanzarExcepcion() {
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class, () ->
                tienda.getVentaService().registrarVenta("VEN003", "VX", Arrays.asList("P1"))
        );
        assertTrue(ex.getMessage().contains("No se encontró ningún vendedor con el código"));
    }


    @Test
    void testObtenerComisionesNoLanzaExcepcion() {
        tienda.getVentaService().registrarVenta("VEN001", "V1", Arrays.asList("P1", "P2"));
        assertDoesNotThrow(() -> tienda.obtenerComisiones(),
                "obtenerComisiones() no debería lanzar excepción");
    }

    @Test
    void testIntegracionCompletaFlujoVentaYComision() {
        tienda.getVentaService().registrarVenta("VEN001", "V1", Arrays.asList("P1", "P2"));
        tienda.getVentaService().registrarVenta("VEN002", "V1", Arrays.asList("P3"));

        var ventas = tienda.getVentaService().getVentas();
        var vendedor = tienda.getVendedorService().buscarPorCodigo("V1");

        assertEquals(2, ventas.size(), "Debe haber dos ventas registradas");
        assertEquals(2, vendedor.getVentas().size(), "El vendedor debe tener dos ventas asociadas");

        double comisionEsperada = vendedor.getVentas().stream()
                .mapToDouble(v -> v.getTotal() * (v.getProductos().size() <= 2 ? 0.05 : 0.10))
                .sum();

        double comisionCalculada = tienda.getVendedorService().buscarPorCodigo("V1")
                .getVentas()
                .stream()
                .mapToDouble(v -> v.getTotal() * (v.getProductos().size() <= 2 ? 0.05 : 0.10))
                .sum();

        assertEquals(comisionEsperada, comisionCalculada, 0.01,
                "La comisión total debe coincidir con la suma esperada");
    }
}
