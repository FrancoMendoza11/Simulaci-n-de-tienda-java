package servicio;

import modelo.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import exception.*;

public class VentaService {
    private final List<Venta> ventas;
    private final ProductoService productoService;
    private final VendedorService vendedorService;

    public VentaService(ProductoService productoService, VendedorService vendedorService) {
        if (productoService == null || vendedorService == null) {
            throw new IllegalArgumentException("Los servicios de producto y vendedor no pueden ser nulos.");
        }
        this.ventas = new ArrayList<>();
        this.productoService = productoService;
        this.vendedorService = vendedorService; 
    }

    public void registrarVenta(String codigoVenta, String codigoVendedor, List<String> codigosProductos) {
        validarDatosDeVenta(codigoVenta, codigoVendedor, codigosProductos);

        Vendedor vendedor = obtenerVendedorPorCodigo(codigoVendedor);
        List<Producto> productosVenta = obtenerProductosPorCodigos(codigosProductos);

        Venta venta = new Venta(codigoVenta, codigoVendedor, productosVenta);
        registrarVentaInterna(venta, vendedor);
    }

    public List<Venta> getVentas() {
    	return Collections.unmodifiableList(new ArrayList<>(ventas)); // copia defensiva
    }

    public void mostrarVentas() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
        } else {
            ventas.forEach(System.out::println);
        }
    }
    
    private void validarDatosDeVenta(String codigoVenta, String codigoVendedor, List<String> codigosProductos) {
        if (codigoVenta == null || codigoVenta.isBlank()) {
            throw new VentaNulaException("El código de la venta no puede estar vacío.");
        }
        if (codigoVendedor == null || codigoVendedor.isBlank()) {
            throw new VendedorNuloException("El código del vendedor no puede estar vacío.");
        }
        if (codigosProductos == null || codigosProductos.isEmpty()) {
            throw new VentaSinProductosException("Debe especificarse al menos un producto en la venta.");
        }
        if (existeVentaConCodigo(codigoVenta)) {
            throw new CodigoVentaDuplicadoException("Ya existe una venta con el código: " + codigoVenta);
        }
    }

    private Vendedor obtenerVendedorPorCodigo(String codigoVendedor) {
        try {
            return vendedorService.buscarPorCodigo(codigoVendedor);
        } catch (IllegalArgumentException e) {
            throw new VendedorNoEncontradoException("Error al buscar el vendedor: " + e.getMessage());
        }
    }

    private List<Producto> obtenerProductosPorCodigos(List<String> codigosProductos) {
        List<Producto> productosVenta = new ArrayList<>();
        for (String codigo : codigosProductos) {
            Producto producto = productoService.buscarPorCodigo(codigo);
            if (producto == null) {
                throw new ProductoNoEncontradoException("No se encontró el producto con código: " + codigo);
            }
            productosVenta.add(producto);
        }
        return productosVenta;
    }

    private void registrarVentaInterna(Venta venta, Vendedor vendedor) {
        ventas.add(venta);
        vendedor.agregarVenta(venta);
    }

    private boolean existeVentaConCodigo(String codigoVenta) {
        return ventas.stream().anyMatch(v -> v.getCodigo().equals(codigoVenta));
    }
}
