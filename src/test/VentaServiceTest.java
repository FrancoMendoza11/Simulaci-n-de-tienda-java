package test;

import modelo.Producto;
import modelo.Vendedor;
import modelo.Venta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import servicio.ProductoService;
import servicio.VendedorService;
import servicio.VentaService;
import exception.*;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VentaServiceTest {

    private ProductoService productoService;
    private VendedorService vendedorService;
    private VentaService ventaService;

    @BeforeEach
    void setUp() {
        productoService = new ProductoService();
        vendedorService = new VendedorService();
        ventaService = new VentaService(productoService, vendedorService);

        productoService.agregarProducto(new Producto("P1", "Mouse", 5000, "Periféricos"));
        productoService.agregarProducto(new Producto("P2", "Teclado", 8000, "Periféricos"));
        productoService.agregarProducto(new Producto("P3", "Monitor", 40000, "Pantallas"));

        vendedorService.agregarVendedor(new Vendedor("V1", "Franco", 100000));
    }

    @Test
    void testRegistrarVentaCorrectamente() {
        List<String> codigosProductos = Arrays.asList("P1", "P2");
        ventaService.registrarVenta("VEN001", "V1", codigosProductos);

        assertEquals(1, ventaService.getVentas().size());

        Venta venta = ventaService.getVentas().get(0);
        assertEquals("VEN001", venta.getCodigo());
        assertEquals("V1", venta.getCodigoVendedor());
        assertEquals(2, venta.getProductos().size());

        Vendedor vendedor = vendedorService.buscarPorCodigo("V1");
        assertEquals(1, vendedor.getVentas().size());
        assertEquals(venta, vendedor.getVentas().get(0));
    }

    @Test
    void testRegistrarVentaVendedorInexistenteLanzaExcepcion() {
        List<String> codigosProductos = Arrays.asList("P1", "P2");

        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class, () ->
                ventaService.registrarVenta("VEN002", "V99", codigosProductos)
        );
        assertTrue(ex.getMessage().contains("No se encontró ningún vendedor con el código"));
        assertTrue(ventaService.getVentas().isEmpty());
    }

    @Test
    void testRegistrarVentaProductoInexistenteLanzaExcepcion() {
        List<String> codigosProductos = Arrays.asList("P1", "XYZ");

        ProductoNoEncontradoException ex = assertThrows(ProductoNoEncontradoException.class, () ->
                ventaService.registrarVenta("VEN003", "V1", codigosProductos)
        );
        assertTrue(ex.getMessage().contains("No se encontró producto con código"));
        assertTrue(ventaService.getVentas().isEmpty());
    }

    @Test
    void testRegistrarVentaCodigoDuplicadoLanzaExcepcion() {
        ventaService.registrarVenta("VEN004", "V1", Arrays.asList("P1"));

        CodigoVentaDuplicadoException ex = assertThrows(CodigoVentaDuplicadoException.class, () ->
                ventaService.registrarVenta("VEN004", "V1", Arrays.asList("P2"))
        );
        assertTrue(ex.getMessage().contains("Ya existe una venta"));
        assertEquals(1, ventaService.getVentas().size());
    }

    @Test
    void testMostrarVentasSinVentasNoLanzaExcepcion() {
        assertDoesNotThrow(() -> ventaService.mostrarVentas());
    }

    @Test
    void testMostrarVentasConVentasNoLanzaExcepcion() {
        ventaService.registrarVenta("VEN001", "V1", Arrays.asList("P1"));
        assertDoesNotThrow(() -> ventaService.mostrarVentas());
    }
    
    @Test
    void testRegistrarVentaSinProductosLanzaExcepcion() {
        List<String> codigosProductos = List.of();

        VentaSinProductosException ex = assertThrows(VentaSinProductosException.class, () ->
                ventaService.registrarVenta("VEN005", "V1", codigosProductos)
        );
        assertTrue(ex.getMessage().contains("Debe especificarse al menos un producto"));
    }
    
    @Test
    void testRegistrarVentaConCodigoVacioLanzaExcepcion() {
        List<String> codigosProductos = Arrays.asList("P1");

        VentaNulaException ex = assertThrows(VentaNulaException.class, () ->
                ventaService.registrarVenta("", "V1", codigosProductos)
        );
        assertTrue(ex.getMessage().contains("El código de la venta no puede estar vacío"));
    }

    @Test
    void testRegistrarVentaConCodigoNuloLanzaExcepcion() {
        List<String> codigosProductos = Arrays.asList("P1");

        VentaNulaException ex = assertThrows(VentaNulaException.class, () ->
                ventaService.registrarVenta(null, "V1", codigosProductos)
        );
        assertTrue(ex.getMessage().contains("El código de la venta no puede estar vacío"));
    }
    
    @Test
    void testRegistrarVentaConVendedorNuloLanzaExcepcion() {
        List<String> codigosProductos = Arrays.asList("P1");

        VendedorNuloException ex = assertThrows(VendedorNuloException.class, () ->
                ventaService.registrarVenta("VEN006", null, codigosProductos)
        );
        assertTrue(ex.getMessage().contains("El código del vendedor no puede estar vacío"));
    }
    
    @Test
    void testGetVentasDevuelveListaInmutable() {
        ventaService.registrarVenta("VEN007", "V1", Arrays.asList("P1"));
        List<Venta> ventas = ventaService.getVentas();
        assertThrows(UnsupportedOperationException.class, () -> ventas.clear());
    }

}
