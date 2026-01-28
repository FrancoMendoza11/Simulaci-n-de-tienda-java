package test;

import modelo.Vendedor;
import servicio.VendedorService;
import exception.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VendedorServiceTest {

    private VendedorService vendedorService;

    @BeforeEach
    void setUp() {
        vendedorService = new VendedorService();
        vendedorService.agregarVendedor(new Vendedor("V1", "Franco", 100000));
        vendedorService.agregarVendedor(new Vendedor("V2", "María", 120000));
    }

    @Test
    void testAgregarVendedor() {
        Vendedor nuevo = new Vendedor("V3", "Carlos", 90000);
        vendedorService.agregarVendedor(nuevo);

        assertEquals(3, vendedorService.getVendedores().size());
        assertTrue(vendedorService.getVendedores().contains(nuevo));
    }

    @Test
    void testAgregarVendedorDuplicadoDebeLanzarExcepcion() {
        Vendedor duplicado = new Vendedor("V1", "Otro Franco", 110000);

        CodigoVendedorDuplicadoException ex = assertThrows(CodigoVendedorDuplicadoException.class, () -> {
            vendedorService.agregarVendedor(duplicado);
        });
        assertTrue(ex.getMessage().contains("Ya existe un vendedor"));
    }

    @Test
    void testAgregarVendedorNuloDebeLanzarExcepcion() {
        VendedorNuloException ex = assertThrows(VendedorNuloException.class, () -> {
            vendedorService.agregarVendedor(null);
        });
        assertTrue(ex.getMessage().contains("no puede ser nulo"));
    }

    @Test
    void testAgregarVendedorConDatosInvalidosDebeLanzarExcepcion() {
        Vendedor invalido = new Vendedor("", "", -5000);
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class, () -> {
            vendedorService.agregarVendedor(invalido);
        });
        assertTrue(ex.getMessage().contains("no puede estar vacío"));
    }

    @Test
    void testBuscarPorCodigoExistente() {
        Vendedor encontrado = vendedorService.buscarPorCodigo("V2");

        assertNotNull(encontrado);
        assertEquals("María", encontrado.getNombre());
        assertEquals(120000, encontrado.getSueldoBase());
    }

    @Test
    void testBuscarPorCodigoInexistenteDebeLanzarExcepcion() {
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class, () -> {
            vendedorService.buscarPorCodigo("XYZ");
        });
        assertTrue(ex.getMessage().contains("No se encontró ningún vendedor"));
    }

    @Test
    void testBuscarPorCodigoVacioDebeLanzarExcepcion() {
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class, () -> {
            vendedorService.buscarPorCodigo("");
        });
        assertTrue(ex.getMessage().contains("El código de búsqueda no puede estar vacío o nulo"));
    }

    @Test
    void testGetVendedoresDevuelveListaCompleta() {
        List<Vendedor> lista = vendedorService.getVendedores();
        assertEquals(2, lista.size());
        assertTrue(lista.stream().anyMatch(v -> v.getNombre().equals("Franco")));
        assertTrue(lista.stream().anyMatch(v -> v.getNombre().equals("María")));
    }

    @Test
    void testGetVendedoresDevuelveCopiaInmutable() {
        List<Vendedor> lista = vendedorService.getVendedores();
        assertThrows(UnsupportedOperationException.class, () -> {
            lista.clear(); // Intentar modificar la lista debe fallar si se devuelve copia inmutable
        });
    }
    
    @Test
    void testAgregarVendedorConCodigoVacioDebeLanzarExcepcion() {
        Vendedor invalido = new Vendedor("", "Juan", 50000);
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class,
                () -> vendedorService.agregarVendedor(invalido));
        assertTrue(ex.getMessage().contains("no puede estar vacío"));
    }

    @Test
    void testAgregarVendedorConNombreVacioDebeLanzarExcepcion() {
        Vendedor invalido = new Vendedor("V3", "", 50000);
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class,
                () -> vendedorService.agregarVendedor(invalido));
        assertTrue(ex.getMessage().contains("no puede estar vacío"));
    }

    @Test
    void testAgregarVendedorConSueldoNegativoDebeLanzarExcepcion() {
        Vendedor invalido = new Vendedor("V3", "Juan", -1000);
        DatosVendedorInvalidosException ex = assertThrows(DatosVendedorInvalidosException.class,
                () -> vendedorService.agregarVendedor(invalido));
        assertTrue(ex.getMessage().contains("El sueldo base del vendedor debe ser mayor a 0"));
    }
    
    @Test
    void testGetVendedoresCuandoNoHayVendedoresDevuelveListaVacia() {
        vendedorService = new VendedorService(); 
        List<Vendedor> lista = vendedorService.getVendedores();
        assertTrue(lista.isEmpty());
    }


}
