package app;

import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner scanner = new Scanner(System.in);
    private final TiendaController tiendaController = new TiendaController();

    public void ejecutar() {
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1 -> tiendaController.menuProductos();
                case 2 -> tiendaController.menuVendedores();
                case 3 -> tiendaController.registrarVenta();
                case 4 -> tiendaController.mostrarVentas();
                case 5 -> tiendaController.mostrarComisiones();
                case 6 -> tiendaController.correrSimulacion();
                case 7 -> {
                    salir = true;
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n===== MENÚ TIENDA =====");
        System.out.println("1. Productos");
        System.out.println("2. Vendedores");
        System.out.println("3. Registrar venta");
        System.out.println("4. Ver todas las ventas");
        System.out.println("5. Ver comisiones");
        System.out.println("6. Correr simulación automática");
        System.out.println("7. Salir");
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Por favor, ingresa un número válido.");
            scanner.next();
        }
        int num = scanner.nextInt();
        scanner.nextLine(); 
        return num;
    }
}
