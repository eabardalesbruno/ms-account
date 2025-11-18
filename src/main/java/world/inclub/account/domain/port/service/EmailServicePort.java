package world.inclub.account.domain.port.service;

public interface EmailServicePort {
    void sendPasswordResetEmail(String to, String token);
}
