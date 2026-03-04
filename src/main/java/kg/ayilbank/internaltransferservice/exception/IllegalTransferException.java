package kg.ayilbank.internaltransferservice.exception;

public class IllegalTransferException extends RuntimeException {
    public IllegalTransferException(String message) {
        super(message);
    }
}
