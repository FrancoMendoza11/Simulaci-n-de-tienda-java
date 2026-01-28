package exception;

public class VendedorSinVentasException extends RuntimeException {
    public VendedorSinVentasException(String mensaje) {
        super(mensaje);
    }
}
