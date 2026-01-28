package servicio;

import modelo.Producto;
import exception.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductoService {

    private final List<Producto> productos;

    public ProductoService() {
        this.productos = new ArrayList<>();
    } 

    public void agregarProducto(Producto producto) {
        validarProductoNoNulo(producto);
        validarCodigoUnico(producto.getCodigo());
        productos.add(producto);
    }

    public Producto buscarPorCodigo(String codigo) {
        validarCadenaNoVacia(codigo, "El código del producto no puede estar vacío");
        return productos.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .orElseThrow(() -> new ProductoNoEncontradoException("No se encontró producto con código: " + codigo));
    }

    public List<Producto> buscarPorCategoria(String categoria) {
        validarCadenaNoVacia(categoria, "La categoría no puede estar vacía");
        List<Producto> resultado = filtrarPorCategoria(categoria);
        validarListaNoVacia(resultado, "No se encontraron productos en la categoría: " + categoria);
        return resultado;
    }

    public List<Producto> buscarPorNombre(String nombre) {
        validarCadenaNoVacia(nombre, "El nombre no puede estar vacío");
        List<Producto> resultado = filtrarPorNombre(nombre);
        validarListaNoVacia(resultado, "No se encontraron productos que coincidan con: " + nombre);
        return resultado;
    }

    public List<Producto> buscarPorRangoDePrecio(double min, double max) {
        validarRangoDePrecio(min, max);
        List<Producto> resultado = filtrarPorRangoDePrecio(min, max);
        validarListaNoVacia(resultado, "No se encontraron productos en el rango de precio: " + min + " - " + max);
        return resultado;
    }

    public List<Producto> getProductos() {
    	return Collections.unmodifiableList(new ArrayList<>(productos)); // devuelve copia defensiva
    }


    private void validarProductoNoNulo(Producto producto) {
        if (producto == null) {
            throw new ProductoNuloException("El producto no puede ser nulo.");
        }
        if (producto.getCodigo() == null || producto.getCodigo().isEmpty()) {
            throw new ProductoNuloException("El producto debe tener un código válido.");
        }
    }

    private void validarCodigoUnico(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                throw new CodigoProductoDuplicadoException("Ya existe un producto con el código: " + codigo);
            }
        }
    }

    private void validarCadenaNoVacia(String valor, String mensaje) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensaje);
        }
    }

    private void validarListaNoVacia(List<?> lista, String mensaje) {
        if (lista == null || lista.isEmpty()) {
            throw new ListaProductoVaciaException(mensaje);
        }
    }

    private void validarRangoDePrecio(double min, double max) {
        if (min < 0 || max < 0) {
            throw new RangoDePrecioInvalidoException("Los precios no pueden ser negativos.");
        }
        if (min > max) {
            throw new RangoDePrecioInvalidoException("El precio mínimo no puede ser mayor que el máximo.");
        }
    }

    private List<Producto> filtrarPorCategoria(String categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria() != null && p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    private List<Producto> filtrarPorNombre(String nombre) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre() != null && p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    private List<Producto> filtrarPorRangoDePrecio(double min, double max) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
