package org.example.smartTune.metier;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendPasswordResetEmail(String to, String token, String frontendUrl) {
        String resetLink = frontendUrl + "/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Réinitialisation de votre mot de passe - SmartTune");
        message.setText("Bonjour,\n\n"
                + "Vous avez demandé la réinitialisation de votre mot de passe.\n\n"
                + "Cliquez sur le lien suivant pour réinitialiser votre mot de passe :\n"
                + resetLink + "\n\n"
                + "Ce lien expirera dans 15 minutes.\n\n"
                + "Si vous n'avez pas demandé cette réinitialisation, ignorez cet email.\n\n"
                + "Cordialement,\nL'équipe SmartTune");

        mailSender.send(message);
    }
}