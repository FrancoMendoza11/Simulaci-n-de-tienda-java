package test;

import modelo.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import servicio.ProductoService;
import exception.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoServiceTest {

    private ProductoService productoService;

    @BeforeEach
    void setUp() {
        productoService = new ProductoService();
        productoService.agregarProducto(new Producto("P1", "Manzana", 100.0, "Frutas"));
        productoService.agregarProducto(new Producto("P2", "Banana", 80.0, "Frutas"));
        productoService.agregarProducto(new Producto("P3", "Leche", 200.0, "Lácteos"));
    }

    @Test
    void testAgregarProductoExitoso() {
        Producto p = new Producto("P4", "Yogur", 150.0, "Lácteos");
        productoService.agregarProducto(p);
        assertEquals(4, productoService.getProductos().size());
    }

    @Test
    void testAgregarProductoRepetidoDebeLanzarExcepcion() {
        Producto repetido = new Producto("P1", "Manzana Verde", 120.0, "Frutas");
        CodigoProductoDuplicadoException ex = assertThrows(CodigoProductoDuplicadoException.class, () ->
                productoService.agregarProducto(repetido)
        );
        assertTrue(ex.getMessage().contains("Ya existe un producto"));
    }

    @Test
    void testAgregarProductoNuloDebeLanzarExcepcion() {
        ProductoNuloException ex = assertThrows(ProductoNuloException.class, () ->
                productoService.agregarProducto(null)
        );
        assertTrue(ex.getMessage().contains("no puede ser nulo"));
    }

    @Test
    void testBuscarPorCodigoExistente() {
        Producto encontrado = productoService.buscarPorCodigo("P2");
        assertNotNull(encontrado);
        assertEquals("Banana", encontrado.getNombre());
    }

    @Test
    void testBuscarPorCodigoInexistenteDebeLanzarExcepcion() {
        ProductoNoEncontradoException ex = assertThrows(ProductoNoEncontradoException.class, () ->
                productoService.buscarPorCodigo("XYZ")
        );
        assertTrue(ex.getMessage().contains("No se encontró producto"));
    }

    @Test
    void testBuscarPorCodigoVacioDebeLanzarExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                productoService.buscarPorCodigo(" ")
        );
        assertTrue(ex.getMessage().contains("no puede estar vacío"));
    }

    @Test
    void testBuscarPorCategoriaExistente() {
        List<Producto> frutas = productoService.buscarPorCategoria("Frutas");
        assertEquals(2, frutas.size());
        assertTrue(frutas.stream().anyMatch(p -> p.getNombre().equals("Manzana")));
    }

    @Test
    void testBuscarPorCategoriaInexistenteDebeLanzarExcepcion() {
        ListaProductoVaciaException ex = assertThrows(ListaProductoVaciaException.class, () ->
                productoService.buscarPorCategoria("Verduras")
        );
        assertTrue(ex.getMessage().contains("No se encontraron productos"));
    }

    @Test
    void testBuscarPorCategoriaVaciaDebeLanzarExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                productoService.buscarPorCategoria("")
        );
        assertTrue(ex.getMessage().contains("no puede estar vacía"));
    }

    @Test
    void testBuscarPorNombreParcial() {
        List<Producto> resultado = productoService.buscarPorNombre("le");
        assertEquals(1, resultado.size());
        assertEquals("Leche", resultado.get(0).getNombre());
    }

    @Test
    void testBuscarPorNombreInexistenteDebeLanzarExcepcion() {
        ListaProductoVaciaException ex = assertThrows(ListaProductoVaciaException.class, () ->
                productoService.buscarPorNombre("galleta")
        );
        assertTrue(ex.getMessage().contains("No se encontraron productos"));
    }

    @Test
    void testBuscarPorNombreVacioDebeLanzarExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                productoService.buscarPorNombre(" ")
        );
        assertTrue(ex.getMessage().contains("no puede estar vacío"));
    }

    @Test
    void testBuscarPorRangoDePrecioExitoso() {
        List<Producto> resultado = productoService.buscarPorRangoDePrecio(90, 150);
        assertEquals(1, resultado.size());
        assertEquals("Manzana", resultado.get(0).getNombre());
    }

    @Test
    void testBuscarPorRangoSinResultadosDebeLanzarExcepcion() {
        ListaProductoVaciaException ex = assertThrows(ListaProductoVaciaException.class, () ->
                productoService.buscarPorRangoDePrecio(1000, 2000)
        );
        assertTrue(ex.getMessage().contains("No se encontraron productos"));
    }

    @Test
    void testBuscarPorRangoNegativoDebeLanzarExcepcion() {
        RangoDePrecioInvalidoException ex = assertThrows(RangoDePrecioInvalidoException.class, () ->
                productoService.buscarPorRangoDePrecio(-10, 100)
        );
        assertTrue(ex.getMessage().contains("no pueden ser negativos"));
    }

    @Test
    void testBuscarPorRangoMinMayorQueMaxDebeLanzarExcepcion() {
        RangoDePrecioInvalidoException ex = assertThrows(RangoDePrecioInvalidoException.class, () ->
                productoService.buscarPorRangoDePrecio(300, 100)
        );
        assertTrue(ex.getMessage().contains("mínimo no puede ser mayor"));
    }
    
    @Test
    void testBuscarPorNombreParcialCaseInsensitive() {
        List<Producto> resultado = productoService.buscarPorNombre("LE");
        assertEquals(1, resultado.size());
        assertEquals("Leche", resultado.get(0).getNombre());
    }
    
    @Test
    void testBuscarPorRangoDePrecioLimites() {
        List<Producto> resultado = productoService.buscarPorRangoDePrecio(100, 200);
        assertEquals(2, resultado.size()); 
    }
    
    @Test
    void testAgregarProductoConPrecioCero() {
        Producto p = new Producto("P5", "Agua", 0, "Bebidas");
        productoService.agregarProducto(p);
        assertEquals(4, productoService.getProductos().size());
    }
    
    @Test
    void testGetProductosDevuelveCopiaInmutable() {
        List<Producto> lista = productoService.getProductos();
        assertThrows(UnsupportedOperationException.class, () -> lista.clear());
    }


}
