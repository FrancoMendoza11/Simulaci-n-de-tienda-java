package exception;

public class VentaSinProductosException extends RuntimeException {
    public VentaSinProductosException(String mensaje) {
        super(mensaje);
    }
}
