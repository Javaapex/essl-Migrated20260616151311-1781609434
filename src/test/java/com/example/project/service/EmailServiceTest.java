package com.example.project.service;

.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
    }

    @Test
    public void sendHtmlEmail_SetsFromAddress() throws MessagingException {
        // Given
        String mailFrom = "test@example.com";
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setFrom(anyString())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(new String[]{"to@example.com"}, new String[]{"cc@example.com"}, new String[]{"bcc@example.com"}, "Subject", "Html Content");

        // Then
        assertThat(helper.getFrom()).isEqualTo(mailFrom);
    }

    @Test
    public void sendHtmlEmail_SetsToRecipients() throws MessagingException {
        // Given
        String[] to = {"to1@example.com", "to2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setTo(anyString())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(to, new String[]{"cc@example.com"}, new String[]{"bcc@example.com"}, "Subject", "Html Content");

        // Then
        assertThat(helper.getTo()).isEqualTo(to);
    }

    @Test
    public void sendHtmlEmail_SetsCcRecipients() throws MessagingException {
        // Given
        String[] cc = {"cc1@example.com", "cc2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setCc(anyString())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(new String[]{"to@example.com"}, cc, new String[]{"bcc@example.com"}, "Subject", "Html Content");

        // Then
        assertThat(helper.getCc()).isEqualTo(cc);
    }

    @Test
    public void sendHtmlEmail_SetsBccRecipients() throws MessagingException {
        // Given
        String[] bcc = {"bcc1@example.com", "bcc2@example.com"};
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);
        when(helper.setBcc(anyString())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(new String[]{"to@example.com"}, new String[]{"cc@example.com"}, bcc, "Subject", "Html Content");

        // Then
        assertThat(helper.getBcc()).isEqualTo(bcc);
    }

    @Test
    public void sendHtmlEmail_ThrowsMessagingException() throws MessagingException {
        // Given
        when(mailSender.send(any())).thenThrow(MessagingException.class);

        // When
        assertThatThrownBy(() -> emailService.sendHtmlEmail(new String[]{"to@example.com"}, new String[]{"cc@example.com"}, new String[]{"bcc@example.com"}, "Subject", "Html Content"))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void sendHtmlEmail_WithNullTo() throws MessagingException {
        // Given
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(null, new String[]{"cc@example.com"}, new String[]{"bcc@example.com"}, "Subject", "Html Content");

        // Then
        assertThat(helper.getTo()).isNull();
    }

    @Test
    public void sendHtmlEmail_WithEmptyTo() throws MessagingException {
        // Given
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), anyBoolean())).thenReturn(helper);

        // When
        emailService.sendHtmlEmail(new String[]{}, new String[]{"cc@example.com"}, new String[]{"bcc@example.com"}, "Subject", "Html Content");

        // Then
        assertThat(helper.getTo()).isEmpty();
    }
}