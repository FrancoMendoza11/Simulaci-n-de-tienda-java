package modelo;

import java.util.List;

public class Venta {
    private String codigo;
    private String codigoVendedor;  
    private List<Producto> productos;
    private double total; 

    public Venta(String codigo, String codigoVendedor, List<Producto> productos) {
        this.codigo = codigo;
        this.codigoVendedor = codigoVendedor;
        this.productos = productos;
        this.total = calcularTotalInterno(); 
    } 

    private double calcularTotalInterno() {
        return productos.stream()
                        .mapToDouble(Producto::getPrecio)
                        .sum();
    }

    public double getTotal() {
        return total;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCodigoVendedor() {
        return codigoVendedor;
    }

    public List<Producto> getProductos() { 
        return productos;
    }

    @Override
    public String toString() {
        return "Venta " + codigo + " - Vendedor: " + codigoVendedor + " - Total: $" + total;
    }
}
