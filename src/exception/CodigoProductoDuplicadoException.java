package exception;

public class CodigoProductoDuplicadoException extends RuntimeException {
    public CodigoProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
