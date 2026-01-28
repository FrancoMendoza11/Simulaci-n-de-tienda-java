package servicio;

import modelo.Venta;
import exception.*;
import modelo.Vendedor;

public class CalculadoraDeComisiones {

    public double calcularComision(Vendedor vendedor) {
        validarVendedor(vendedor);

        double totalComision = 0;
        for (Venta venta : vendedor.getVentas()) {
            validarVenta(venta, vendedor);
            totalComision += calcularComisionDeVenta(venta);
        }
 
        return totalComision;
    }

    private void validarVendedor(Vendedor vendedor) {
        if (vendedor == null) {
            throw new VendedorNuloException("El vendedor no puede ser nulo.");
        }
        if (vendedor.getVentas() == null || vendedor.getVentas().isEmpty()) {
            throw new VendedorSinVentasException("El vendedor " + vendedor.getNombre() + " no tiene ventas registradas.");
        }
    }

    private void validarVenta(Venta venta, Vendedor vendedor) {
        if (venta == null) {
            throw new VentaNulaException("Se encontró una venta nula en la lista del vendedor " + vendedor.getNombre());
        }
        if (venta.getProductos() == null || venta.getProductos().isEmpty()) {
            throw new VentaSinProductosException("La venta " + venta.getCodigo() + " no tiene productos.");
        }
    }

    private double calcularComisionDeVenta(Venta venta) {
        int cantidadProductos = venta.getProductos().size();
        double totalVenta = venta.getTotal();
        double porcentaje = (cantidadProductos > 2) ? 0.10 : 0.05;
        return totalVenta * porcentaje;
    }
}
