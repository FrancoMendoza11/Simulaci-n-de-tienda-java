package servicio;

import modelo.Vendedor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import exception.*;

public class VendedorService {
    private final List<Vendedor> vendedores;

    public VendedorService() {
        this.vendedores = new ArrayList<>();
    }

    public void agregarVendedor(Vendedor vendedor) {
        validarVendedor(vendedor);
        verificarCodigoDuplicado(vendedor.getCodigo());
        vendedores.add(vendedor);
    }

    public Vendedor buscarPorCodigo(String codigo) {
        validarCodigo(codigo);
        return vendedores.stream()
                .filter(v -> v.getCodigo().equals(codigo))
                .findFirst()
                .orElseThrow(() ->
                        new DatosVendedorInvalidosException("No se encontró ningún vendedor con el código: " + codigo));
    }

    public List<Vendedor> getVendedores() {
    	return Collections.unmodifiableList(new ArrayList<>(vendedores)); // se devuelve una copia para evitar modificaciones externas
    }

    private void validarVendedor(Vendedor vendedor) {
        if (vendedor == null) {
            throw new VendedorNuloException("El vendedor no puede ser nulo.");
        }
        if (vendedor.getCodigo() == null || vendedor.getCodigo().isBlank()) {
            throw new DatosVendedorInvalidosException("El código del vendedor no puede estar vacío.");
        }
        if (vendedor.getNombre() == null || vendedor.getNombre().isBlank()) {
            throw new DatosVendedorInvalidosException("El nombre del vendedor no puede estar vacío.");
        }
        if (vendedor.getSueldoBase() <= 0) {
            throw new DatosVendedorInvalidosException("El sueldo base del vendedor debe ser mayor a 0.");
        }
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new DatosVendedorInvalidosException("El código de búsqueda no puede estar vacío o nulo.");
        }
    }

    private void verificarCodigoDuplicado(String codigo) {
        boolean existe = vendedores.stream().anyMatch(v -> v.getCodigo().equals(codigo));
        if (existe) {
            throw new CodigoVendedorDuplicadoException("Ya existe un vendedor con el código: " + codigo);
        }
    }
}
