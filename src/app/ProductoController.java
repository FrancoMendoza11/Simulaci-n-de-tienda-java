package app;

import modelo.Producto;
import servicio.Tienda;

import java.util.List;
import java.util.Scanner;

public class ProductoController {
    private final Tienda tienda;
    private final Scanner scanner = new Scanner(System.in);

    public ProductoController(Tienda tienda) {
        this.tienda = tienda;
    }

    public void menuProductos() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MENÚ PRODUCTOS ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar todos los productos");
            System.out.println("3. Buscar producto por código");
            System.out.println("4. Buscar productos por nombre");
            System.out.println("5. Buscar productos por categoría");
            System.out.println("6. Buscar productos por rango de precio");
            System.out.println("7. Volver");

            int opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> listarProductos();
                case 3 -> buscarProductoPorCodigo();
                case 4 -> buscarProductoPorNombre();
                case 5 -> buscarProductoPorCategoria();
                case 6 -> buscarProductoPorRangoDePrecio();
                case 7 -> volver = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void agregarProducto() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        double precio = leerDouble("Precio: ");
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        try {
            tienda.getProductoService().agregarProducto(new Producto(codigo, nombre, precio, categoria));
            System.out.println("Producto agregado con éxito.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarProductos() {
        List<Producto> productos = tienda.getProductoService().getProductos();
        if (productos.isEmpty()) System.out.println("No hay productos registrados.");
        else productos.forEach(System.out::println);
    }

    private void buscarProductoPorCodigo() {
        System.out.print("Código del producto: ");
        String codigo = scanner.nextLine();
        try {
            Producto p = tienda.getProductoService().buscarPorCodigo(codigo);
            System.out.println(p);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarProductoPorNombre() {
        System.out.print("Nombre o parte del nombre: ");
        String nombre = scanner.nextLine();
        try {
            List<Producto> encontrados = tienda.getProductoService().buscarPorNombre(nombre);
            encontrados.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarProductoPorCategoria() {
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();
        try {
            List<Producto> encontrados = tienda.getProductoService().buscarPorCategoria(categoria);
            encontrados.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarProductoPorRangoDePrecio() {
        double min = leerDouble("Precio mínimo: ");
        double max = leerDouble("Precio máximo: ");
        try {
            List<Producto> encontrados = tienda.getProductoService().buscarPorRangoDePrecio(min, max);
            encontrados.forEach(System.out::println);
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
