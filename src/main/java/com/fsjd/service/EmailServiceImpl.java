package com.fsjd.service;

import com.fsjd.model.EmailModel;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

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

            helper.setTo(emailModel.getTo());
            helper.setCc(emailModel.getCc());
            helper.setSubject(emailModel.getSubject());
            helper.setText(emailModel.getBody());

            if (emailModel.getAttachment() != null) {
                File file = new File(emailModel.getAttachment());

                if (!file.exists()) {
                    throw new RuntimeException("File not found: " + file.getAbsolutePath());
                }

                    helper.addAttachment(file.getName(), file);
            }

            javaMailSender.send(mimeMessage);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}
