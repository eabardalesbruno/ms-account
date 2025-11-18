package world.inclub.account.infraestructure.exceptions;

public class InvalidAccountDataException extends RuntimeException {
    private final String errorCode;

    public InvalidAccountDataException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
