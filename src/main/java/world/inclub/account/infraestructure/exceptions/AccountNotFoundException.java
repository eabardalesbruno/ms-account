package world.inclub.account.infraestructure.exceptions;

public class AccountNotFoundException extends AccountDomainException {
    
    public AccountNotFoundException(String message) {
        super(message, "PAYMENT_NOT_FOUND");
    }
    
    public AccountNotFoundException(String message, Throwable cause) {
        super(message, "PAYMENT_NOT_FOUND", cause);
    }
    
    public static AccountNotFoundException withId(Long id) {
        return new AccountNotFoundException(
            String.format("No se encontró un pago con el ID '%d'.", id)
        );
    }
}
