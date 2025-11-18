package world.inclub.account.infraestructure.exceptions;

public abstract class AccountDomainException extends RuntimeException {
    
    private final String errorCode;
    
    protected AccountDomainException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    protected AccountDomainException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}