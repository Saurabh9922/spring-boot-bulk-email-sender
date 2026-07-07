package com.saurabh.bulkemail.service;

import com.saurabh.bulkemail.model.EmailResult;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${email.resume.path}")
    private String resumePath;

    @Value("${email.delay.min-seconds:20}")
    private int minDelaySeconds;

    @Value("${email.delay.max-seconds:30}")
    private int maxDelaySeconds;

    @Value("${email.subject}")
    private String defaultSubject;

    @Value("${email.message}")
    private String defaultMessage;

    /**
     * Send emails to all recruiters, one at a time, waiting a randomized
     * 20-30 second delay between each send. Continues to the next recruiter
     * even if one send fails.
     */
    public EmailResult sendBulkEmails(List<String> emails,
                                      String subject,
                                      String message) {

        EmailResult result = new EmailResult();

        if (subject == null || subject.isBlank()) {
            subject = defaultSubject;
        }

        if (message == null || message.isBlank()) {
            message = defaultMessage;
        }

        result.setTotalEmails(emails.size());

        for (int i = 0; i < emails.size(); i++) {

            String email = emails.get(i);

            try {

                sendSingleEmail(email, subject, message);

                result.setSuccessCount(result.getSuccessCount() + 1);
                result.getSuccessEmails().add(email);

                writeLog("logs/sent-log.txt", email + " : SUCCESS");

            } catch (Exception e) {

                result.setFailedCount(result.getFailedCount() + 1);
                result.getFailedEmails().add(email);

                writeLog("logs/failed-log.txt", email + " : FAILED : " + e.getMessage());
            }

            // Wait before sending the next email (skip the wait after the
            // last one). This is outside the try/catch above so a failed
            // send is never counted twice, and the delay always applies
            // regardless of whether the previous send succeeded or failed.
            boolean isLastEmail = (i == emails.size() - 1);

            if (!isLastEmail) {
                try {
                    int delaySeconds = ThreadLocalRandom.current()
                            .nextInt(minDelaySeconds, maxDelaySeconds + 1);
                    Thread.sleep(delaySeconds * 1000L);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break; // stop sending if the thread is interrupted
                }
            }
        }

        return result;
    }

    /**
     * Send one email with the resume attached from the classpath.
     */
    private void sendSingleEmail(String to,
                                 String subject,
                                 String body) throws Exception {

        MimeMessage mimeMessage = mailSender.createMimeMessage();

        MimeMessageHelper helper =
                new MimeMessageHelper(mimeMessage, true, "UTF-8");

        helper.setFrom(fromEmail);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(body);

        // Attach Resume - read from the classpath so this also works
        // once the app is packaged into a jar (not just in the IDE).
        String fileName = new File(resumePath).getName();

        ClassPathResource resumeResource = new ClassPathResource("resume/" + fileName);

        if (!resumeResource.exists()) {
            throw new IllegalStateException(
                    "Resume file not found on classpath at resume/" + fileName +
                    ". Place your resume PDF in src/main/resources/resume/ " +
                    "with a filename matching email.resume.path in application.properties.");
        }

        helper.addAttachment(fileName, resumeResource);

        mailSender.send(mimeMessage);
    }

    /**
     * Write Success / Failed Logs
     */
    private void writeLog(String fileName,
                          String message) {

        try {

            File folder = new File("logs");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            try (FileWriter writer = new FileWriter(fileName, true)) {
                writer.write(
                        LocalDateTime.now()
                                + " : "
                                + message
                                + System.lineSeparator()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
