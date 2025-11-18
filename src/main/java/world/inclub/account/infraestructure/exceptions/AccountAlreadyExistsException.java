package world.inclub.account.infraestructure.exceptions;

public class AccountAlreadyExistsException extends RuntimeException {
    
    public AccountAlreadyExistsException(String message) {
        super(message);
    }
    
    public AccountAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static AccountAlreadyExistsException withCode(String code) {
        return new AccountAlreadyExistsException(
            String.format("Ya existe una moneda con el código '%s'. Por favor, use un código diferente.", code)
        );
    }
}

