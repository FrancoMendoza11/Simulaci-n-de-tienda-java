package app;

import servicio.Tienda;
import modelo.Producto;
import modelo.Vendedor;
import modelo.Venta;

import java.util.List;
import java.util.Map;

public class TiendaController {

    private final Tienda tienda;
    private final ProductoController productoController;
    private final VendedorController vendedorController;
    private final VentaController ventaController;

    public TiendaController() {
        this.tienda = new Tienda();
        this.productoController = new ProductoController(tienda);
        this.vendedorController = new VendedorController(tienda);
        this.ventaController = new VentaController(tienda);
    }

    public void menuProductos() {
        try {
            productoController.menuProductos();
        } catch (Exception e) {
            System.err.println("Error en menú de productos: " + e.getMessage());
        }
    }

    public void menuVendedores() {
        try {
            vendedorController.menuVendedores();
        } catch (Exception e) {
            System.err.println("Error en menú de vendedores: " + e.getMessage());
        }
    }

    public void registrarVenta() {
        try {
            ventaController.registrarVenta();
        } catch (Exception e) {
            System.err.println("Error al registrar la venta: " + e.getMessage());
        }
    }

    public void mostrarVentas() {
        try {
            List<Venta> ventas = tienda.obtenerVentas(); 
            if (ventas.isEmpty()) {
                System.out.println("No hay ventas registradas.");
            } else {
                System.out.println("--- Ventas registradas ---");
                ventas.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.err.println("Error al mostrar las ventas: " + e.getMessage());
        }
    }

  
    public void mostrarComisiones() {
        try {
            Map<Vendedor, Double> comisiones = tienda.obtenerComisiones();
            if (comisiones.isEmpty()) {
                System.out.println("No hay vendedores para calcular comisiones.");
                return;
            }

            System.out.println("--- Comisiones de vendedores ---");
            comisiones.forEach((vendedor, comision) ->
                System.out.println(vendedor.getNombre() + " -> $" + comision)
            );

        } catch (Exception e) {
            System.err.println("Error al mostrar las comisiones: " + e.getMessage());
        }
    }



 
    public void correrSimulacion() {
        System.out.println("\n--- Iniciando simulación automática ---");

        agregarProductoSimulado("P001", "Camisa", 1200, "Ropa");
        agregarProductoSimulado("P002", "Pantalón", 2500, "Ropa");

        agregarVendedorSimulado("V001", "Juan", 50000);
        agregarVendedorSimulado("V002", "Ana", 55000);

        registrarVentaSimulada("S001", "V001", List.of("P001", "P002"));
        registrarVentaSimulada("S002", "V002", List.of("P001"));

        System.out.println("\n--- Resultados de la simulación ---");
        mostrarVentas();
        mostrarComisiones();

        System.out.println("\n--- Simulación finalizada ---");
    }


    private void agregarProductoSimulado(String codigo, String nombre, double precio, String categoria) {
        try {
            tienda.getProductoService().agregarProducto(new Producto(codigo, nombre, precio, categoria));
            System.out.println("Producto agregado: " + codigo + " - " + nombre);
        } catch (Exception e) {
            System.err.println("Error al agregar producto " + codigo + ": " + e.getMessage());
        }
    }

    private void agregarVendedorSimulado(String codigo, String nombre, double sueldo) {
        try {
            tienda.getVendedorService().agregarVendedor(new Vendedor(codigo, nombre, sueldo));
            System.out.println("Vendedor agregado: " + codigo + " - " + nombre);
        } catch (Exception e) {
            System.err.println("Error al agregar vendedor " + codigo + ": " + e.getMessage());
        }
    }

    private void registrarVentaSimulada(String codigoVenta, String codigoVendedor, List<String> codigosProductos) {
        try {
            tienda.getVentaService().registrarVenta(codigoVenta, codigoVendedor, codigosProductos);
            System.out.println("Venta registrada: " + codigoVenta + " por Vendedor " + codigoVendedor);
        } catch (Exception e) {
            System.err.println("Error al registrar venta " + codigoVenta + ": " + e.getMessage());
        }
    }


    public int leerEntero(String mensaje) {
        return productoController.leerEntero(mensaje);
    }
}
