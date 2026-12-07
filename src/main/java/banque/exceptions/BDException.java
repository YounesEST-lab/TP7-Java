package banque.exceptions;

public class BDException extends RuntimeException {
    public BDException(String message, Throwable cause) {
        super(message,cause);
    }
}
