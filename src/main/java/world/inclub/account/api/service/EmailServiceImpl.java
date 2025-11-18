package world.inclub.account.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import world.inclub.account.domain.port.service.EmailServicePort;

@Service
public class EmailServiceImpl implements EmailServicePort {
    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendPasswordResetEmail(String to, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Recuperación de contraseña");
        message.setText("Tu código de recuperación es: " + token + "\nEste código es válido por 1 minuto.");
        mailSender.send(message);
    }
}
