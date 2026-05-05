package com.etc.email_server.presentation.rest;

import com.etc.email_server.infrastructure.email.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/emails")
public class EmailSenderController {
    private static final Logger logger = LoggerFactory.getLogger(EmailSenderController.class);

    private final EmailService emailService;

    public EmailSenderController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("")
    public String getMethodName() {
        return "Hello from Email server";
    }
    

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        logger.info("Sending email with subject '{}' to '{}'", request.subject(), request.to());
        emailService.sendEmail(request.to(), request.subject(), request.body());
        return ResponseEntity.ok("Email sent successfully");
    }

    public record EmailRequest(String to, String subject, String body) {}
}
