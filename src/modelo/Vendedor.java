package modelo;

import java.util.ArrayList;
import java.util.List;

public class Vendedor {
    private String codigo;
    private String nombre;
    private double sueldoBase;
    private List<Venta> ventas;

    public Vendedor(String codigo, String nombre, double sueldoBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.ventas = new ArrayList<>(); 
    }

    public void agregarVenta(Venta venta) { 
        ventas.add(venta); 
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getSueldoBase() { return sueldoBase; }
    public List<Venta> getVentas() { return ventas; }

    @Override
    public String toString() {
        return "Vendedor: " + nombre + " (Código: " + codigo + ") - Sueldo base: $" + sueldoBase;
    }
}
