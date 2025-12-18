package com.example.electricite.service;

import com.example.electricite.model.Reclamation;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendReclamationNotification(Reclamation reclamation) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Destinataire : administrateur
            helper.setTo("yosri.jemai@gmail.com");

            // Expéditeur (From) : compte Gmail authentifié
            helper.setFrom(reclamation.getEmail(), "Formulaire Réclamation");

            // ✅ Champ Reply-To : client (vous pouvez répondre au client directement)
            helper.setReplyTo(reclamation.getEmail());

            // Sujet
            helper.setSubject("Nouvelle réclamation de " + reclamation.getName());

            // Corps HTML
            String htmlContent = buildAdminNotificationContent(reclamation);
            helper.setText(htmlContent, true);

            // Logo (facultatif)
            ClassPathResource logo = new ClassPathResource("static/logo.png");
            if (logo.exists()) {
                helper.addInline("logo", logo);
            }

            mailSender.send(message);
            logger.info("Réclamation envoyée de {} vers admin", reclamation.getEmail());
        } catch (Exception e) {
            logger.error("Erreur d'envoi d'email: {}", e.getMessage(), e);
        }
    }

    private String buildAdminNotificationContent(Reclamation reclamation) {
        return "<!DOCTYPE html>" +
                "<html lang='fr'>" +
                "<head><meta charset='UTF-8'>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; background-color: #f9f9f9; padding: 20px; }" +
                ".container { background-color: #fff; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }" +
                "h2 { color: #0a2e5a; }" +
                ".info-item { margin-bottom: 10px; }" +
                ".label { font-weight: bold; color: #0a2e5a; }" +
                ".footer { margin-top: 30px; font-size: 12px; color: #777; text-align: center; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<img src='cid:logo' alt='Logo' style='max-height: 50px; margin-bottom: 20px;'/>" +
                "<h2>Nouvelle réclamation client</h2>" +
                "<div class='info-item'><span class='label'>Nom :</span> " + reclamation.getName() + "</div>" +
                "<div class='info-item'><span class='label'>Email :</span> " + reclamation.getEmail() + "</div>" +
                "<div class='info-item'><span class='label'>Téléphone :</span> " + reclamation.getPhone() + "</div>" +
                "<div class='info-item'><span class='label'>Adresse :</span> " + reclamation.getAddress() + "</div>" +
                "<div class='info-item'><span class='label'>Service :</span> " + reclamation.getServiceType() + "</div>" +
                "<div class='info-item'><span class='label'>Date :</span> " + reclamation.getCreatedAt() + "</div>" +
                "<h3>Description du projet</h3>" +
                "<p>" + reclamation.getProjectDescription() + "</p>" +
                "<div class='footer'>Cet email a été généré automatiquement - JEM Electricité</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }
}
