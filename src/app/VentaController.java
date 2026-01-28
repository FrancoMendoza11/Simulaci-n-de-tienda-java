package app;

import servicio.Tienda;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VentaController {
    private final Tienda tienda;
    private final Scanner scanner = new Scanner(System.in);

    public VentaController(Tienda tienda) {
        this.tienda = tienda;
    }

    public void registrarVenta() {
        System.out.print("Código de la venta: ");
        String codVenta = scanner.nextLine();
        System.out.print("Código del vendedor: ");
        String codVendedor = scanner.nextLine();

        List<String> codigosProductos = new ArrayList<>();
        System.out.println("Ingrese los códigos de productos (escribe 'fin' para terminar):");
        while (true) {
            String cod = scanner.nextLine();
            if (cod.equalsIgnoreCase("fin")) break;
            codigosProductos.add(cod);
        }

        try {
            tienda.getVentaService().registrarVenta(codVenta, codVendedor, codigosProductos);
            System.out.println("Venta registrada con éxito.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al registrar la venta: " + e.getMessage());
        }
    }

    public void mostrarVentas() {
        try {
            tienda.obtenerVentas();
        } catch (Exception e) {
            System.out.println("Error al mostrar las ventas: " + e.getMessage());
        }
    }

    public void mostrarComisiones() {
        try {
            tienda.obtenerComisiones();
        } catch (Exception e) {
            System.out.println("Error al mostrar las comisiones: " + e.getMessage());
        }
    }

    public int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Ingresa un número válido.");
            scanner.next();
        }
        int num = scanner.nextInt();
        scanner.nextLine();
        return num;
    }

    public double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println("Ingresa un número válido.");
            scanner.next();
        }
        double num = scanner.nextDouble();
        scanner.nextLine();
        return num;
    }
}
