package com.fsjd.service;

import com.fsjd.model.EmailModel;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements IEmailService {

    private final JavaMailSender javaMailSender;

    @Override
    public void sendEmail(EmailModel emailModel) {

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            //  TO (single + multiple)
            helper.setTo(parseEmails(emailModel.getTo()));

            //  CC
            String[] cc = parseEmails(emailModel.getCc());
            if (cc != null) {
                helper.setCc(cc);
            }

            //  BCC
            String[] bcc = parseEmails(emailModel.getBcc());
            if (bcc != null) {
                helper.setBcc(bcc);
            }

            // Subject & Body
            helper.setSubject(emailModel.getSubject() != null ? emailModel.getSubject() : "");
            helper.setText(emailModel.getBody() != null ? emailModel.getBody() : "", true);

            // Attachment
            if (emailModel.getAttachment() != null && !emailModel.getAttachment().isEmpty()) {

                File file = new File(emailModel.getAttachment());

                if (!file.exists()) {
                    log.error("File not found: {}", file.getAbsolutePath());
                    throw new RuntimeException("File not found: " + file.getAbsolutePath());
                }

                helper.addAttachment(file.getName(), file);
            }

            javaMailSender.send(mimeMessage);

            log.info("Email sent successfully to: {}", emailModel.getTo());

        } catch (Exception e) {
            log.error("Error while sending email", e);
            throw new RuntimeException("Failed to send email", e);
        }
    }

    // Utility method (handles single + multiple emails)
    private String[] parseEmails(String emails) {
        if (emails == null || emails.trim().isEmpty()) {
            return null;
        }

        return Arrays.stream(emails.split(","))
                .map(String::trim)
                .filter(e -> !e.isEmpty())
                .toArray(String[]::new);
    }
}