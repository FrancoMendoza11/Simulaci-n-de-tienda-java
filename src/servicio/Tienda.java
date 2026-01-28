package servicio;

import modelo.*;
import exception.*;
import java.util.*;

public class Tienda {

    private final ProductoService productoService;
    private final VendedorService vendedorService;
    private final VentaService ventaService;
    private final CalculadoraDeComisiones calculadora;

    public Tienda() { 
        this.productoService = new ProductoService();
        this.vendedorService = new VendedorService();
        this.ventaService = new VentaService(productoService, vendedorService);
        this.calculadora = new CalculadoraDeComisiones();
    }

    public List<Venta> obtenerVentas() {
        List<Venta> ventas = ventaService.getVentas();
        if (ventas == null || ventas.isEmpty()) {
            throw new VentasNoRegistradasException("No hay ventas registradas en la tienda.");
        }
        return ventas;
    }

    public Map<Vendedor, Double> obtenerComisiones() {
        List<Vendedor> vendedores = vendedorService.getVendedores();
        if (vendedores == null || vendedores.isEmpty()) {
            throw new VendedoresNoRegistradosException("No hay vendedores registrados en la tienda.");
        }

        Map<Vendedor, Double> comisiones = new LinkedHashMap<>();
        for (Vendedor v : vendedores) {
            if (v.getVentas() != null && !v.getVentas().isEmpty()) {
                comisiones.put(v, calculadora.calcularComision(v));
            }
        }
        return comisiones;
    }


    public ProductoService getProductoService() { return productoService; }
    public VendedorService getVendedorService() { return vendedorService; }
    public VentaService getVentaService() { return ventaService; }
}
