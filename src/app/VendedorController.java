package app;

import modelo.Vendedor;
import servicio.Tienda;

import java.util.List;
import java.util.Scanner;

public class VendedorController {
    private final Tienda tienda;
    private final Scanner scanner = new Scanner(System.in);

    public VendedorController(Tienda tienda) {
        this.tienda = tienda;
    }

    public void menuVendedores() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MENÚ VENDEDORES ---");
            System.out.println("1. Agregar vendedor");
            System.out.println("2. Listar todos los vendedores");
            System.out.println("3. Buscar vendedor por código");
            System.out.println("4. Volver");

            int opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1 -> agregarVendedor();
                case 2 -> listarVendedores();
                case 3 -> buscarVendedorPorCodigo();
                case 4 -> volver = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void agregarVendedor() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        double sueldo = leerDouble("Sueldo base: ");

        try {
            tienda.getVendedorService().agregarVendedor(new Vendedor(codigo, nombre, sueldo));
            System.out.println("Vendedor agregado con éxito.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarVendedores() {
        try {
            List<Vendedor> vendedores = tienda.getVendedorService().getVendedores();
            if (vendedores.isEmpty()) {
                System.out.println("No hay vendedores registrados.");
            } else {
                vendedores.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarVendedorPorCodigo() {
        System.out.print("Código del vendedor: ");
        String codigo = scanner.nextLine();
        try {
            Vendedor vendedor = tienda.getVendedorService().buscarPorCodigo(codigo);
            System.out.println(vendedor);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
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

    private double leerDouble(String mensaje) {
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
