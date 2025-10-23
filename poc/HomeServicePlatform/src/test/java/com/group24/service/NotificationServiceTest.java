package com.group24.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private NotificationService notificationService;

    private String recipientEmail;
    private String emailSubject;
    private String emailBody;

    @BeforeEach
    void setUp() {
        recipientEmail = "customer@example.com";
        emailSubject = "Booking Confirmation";
        emailBody = "Your booking has been confirmed for tomorrow at 10:00 AM.";
    }

    @Test
    void testSendEmail_Success() {
        // Arrange
        doNothing().when(mailSender).send(any(SimpleMailMessage.class));

        // Act
        boolean result = notificationService.sendEmail(recipientEmail, emailSubject, emailBody);

        // Assert
        assertTrue(result);
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }

    @Test
    void testSendEmail_VerifyEmailDetails() {
        // Arrange
        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        doNothing().when(mailSender).send(messageCaptor.capture());

        // Act
        boolean result = notificationService.sendEmail(recipientEmail, emailSubject, emailBody);

        // Assert
        assertTrue(result);

        SimpleMailMessage capturedMessage = messageCaptor.getValue();
        assertNotNull(capturedMessage);
        assertEquals(recipientEmail, capturedMessage.getTo()[0]);
        assertEquals(emailSubject, capturedMessage.getSubject());
        assertEquals(emailBody, capturedMessage.getText());
        assertEquals("noreply@homeserviceplatform.com", capturedMessage.getFrom());

        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }
}
