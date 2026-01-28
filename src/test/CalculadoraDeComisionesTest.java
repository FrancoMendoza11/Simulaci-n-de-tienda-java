package test;

import modelo.*;
import servicio.CalculadoraDeComisiones;
import exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDeComisionesTest {

    private CalculadoraDeComisiones calculadora;
    private Vendedor vendedor;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraDeComisiones();
        vendedor = new Vendedor("V1", "Franco", 100000);
    }

    @Test
    void calcularComisionDebeLanzarExcepcionSiVendedorEsNull() {
        Exception ex = assertThrows(VendedorNuloException.class, () -> {
            calculadora.calcularComision(null);
        });
        assertEquals("El vendedor no puede ser nulo.", ex.getMessage());
    }

    @Test
    void calcularComisionDebeLanzarExcepcionSiVendedorNoTieneVentas() {
        Exception ex = assertThrows(VendedorSinVentasException.class, () -> {
            calculadora.calcularComision(vendedor);
        });
        assertEquals("El vendedor Franco no tiene ventas registradas.", ex.getMessage());
    }

    @Test
    void calcularComisionDebeLanzarExcepcionSiUnaVentaEsNula() {
        vendedor.agregarVenta(null);

        Exception ex = assertThrows(VentaNulaException.class, () -> {
            calculadora.calcularComision(vendedor);
        });
        assertTrue(ex.getMessage().contains("venta nula"));
    }

    @Test
    void calcularComisionDebeLanzarExcepcionSiUnaVentaNoTieneProductos() {
        Venta ventaSinProductos = new Venta("VENTA1", vendedor.getCodigo(), List.of());
        vendedor.agregarVenta(ventaSinProductos);

        Exception ex = assertThrows(VentaSinProductosException.class, () -> {
            calculadora.calcularComision(vendedor);
        });
        assertTrue(ex.getMessage().contains("no tiene productos"));
    }

    @Test
    void vendedorConDosProductosDebeTenerCincoPorciento() {
        Producto p1 = new Producto("P1", "Mouse", 5000, "Periféricos");
        Producto p2 = new Producto("P2", "Teclado", 10000, "Periféricos");

        Venta venta = new Venta("VENTA1", vendedor.getCodigo(), List.of(p1, p2));
        vendedor.agregarVenta(venta);

        double comision = calculadora.calcularComision(vendedor);
        double esperado = venta.getTotal() * 0.05;

        assertEquals(esperado, comision, 0.01);
    }

    @Test
    void vendedorConMasDeDosProductosDebeTenerDiezPorciento() {
        Producto p1 = new Producto("P1", "Mouse", 5000, "Periféricos");
        Producto p2 = new Producto("P2", "Teclado", 10000, "Periféricos");
        Producto p3 = new Producto("P3", "Monitor", 80000, "Pantallas");

        Venta venta = new Venta("VENTA2", vendedor.getCodigo(), List.of(p1, p2, p3));
        vendedor.agregarVenta(venta);

        double comision = calculadora.calcularComision(vendedor);
        double esperado = venta.getTotal() * 0.10;

        assertEquals(esperado, comision, 0.01);
    }

    @Test
    void comisionDebeSumarsePorMultiplesVentas() {
        // Primera venta → 5%
        Producto p1 = new Producto("P1", "Mouse", 5000, "Periféricos");
        Venta v1 = new Venta("V1", vendedor.getCodigo(), List.of(p1));
        vendedor.agregarVenta(v1);

        // Segunda venta → 10%
        Producto p2 = new Producto("P2", "Teclado", 10000, "Periféricos");
        Producto p3 = new Producto("P3", "Monitor", 80000, "Pantallas");
        Producto p4 = new Producto("P4", "Notebook", 300000, "Computadoras");
        Venta v2 = new Venta("V2", vendedor.getCodigo(), List.of(p2, p3, p4));
        vendedor.agregarVenta(v2);

        double comision = calculadora.calcularComision(vendedor);
        double esperado = v1.getTotal()  * 0.05 + v2.getTotal()  * 0.10;

        assertEquals(esperado, comision, 0.01);
    }
    
    @Test
    void comisionDebeLanzarExcepcionSiHayVentaSinProductosEntreVariasVentas() {
        Producto p = new Producto("P1", "Mouse", 5000, "Periféricos");
        vendedor.agregarVenta(new Venta("V1", vendedor.getCodigo(), List.of(p)));
        vendedor.agregarVenta(new Venta("V2", vendedor.getCodigo(), List.of())); // venta vacía

        assertThrows(VentaSinProductosException.class, () -> calculadora.calcularComision(vendedor));
    }

    
    @Test
    void calcularComisionMultiplesVendedoresNoSeInterfieren() {
        Vendedor otroVendedor = new Vendedor("V2", "Maria", 90000);
        Producto p1 = new Producto("P1", "Mouse", 5000, "Periféricos");
        vendedor.agregarVenta(new Venta("V1", vendedor.getCodigo(), List.of(p1)));
        otroVendedor.agregarVenta(new Venta("V2", otroVendedor.getCodigo(), List.of(p1)));

        CalculadoraDeComisiones calc = new CalculadoraDeComisiones();
        double com1 = calc.calcularComision(vendedor);
        double com2 = calc.calcularComision(otroVendedor);

        assertEquals(com1, p1.getPrecio() * 0.05, 0.01);
        assertEquals(com2, p1.getPrecio() * 0.05, 0.01);
    }
    
    @Test
    void calcularComisionVentaConProductoGratis() {
        Producto gratis = new Producto("P2", "Promocion", 0, "Ofertas");
        vendedor.agregarVenta(new Venta("V3", vendedor.getCodigo(), List.of(gratis)));

        double comision = calculadora.calcularComision(vendedor);
        assertEquals(0, comision, 0.01);
    }
    
}
