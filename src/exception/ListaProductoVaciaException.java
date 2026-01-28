package exception;

public class ListaProductoVaciaException extends RuntimeException {
    public ListaProductoVaciaException(String mensaje) {
        super(mensaje);
    }
}
