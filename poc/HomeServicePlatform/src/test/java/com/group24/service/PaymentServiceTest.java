package com.group24.service;

import com.group24.dto.PaymentRequestDTO;
import com.group24.entity.Payments;
import com.group24.repository.PaymentRepository;
import com.group24.service.payments.impl.PaymentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private PaymentRequestDTO paymentRequestDTO;
    private Payments payment;

    @BeforeEach
    void setUp() {
        paymentRequestDTO = new PaymentRequestDTO();
        paymentRequestDTO.setFromAccount("NL91ABNA0417164300");
        paymentRequestDTO.setToAccount("NL12RABO0123456789");
        paymentRequestDTO.setAmount(150.00);
        paymentRequestDTO.setProvider("Stripe");

        payment = new Payments();
        payment.setId("payment-uuid-123");
        payment.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        payment.setFromAccount("NL91ABNA0417164300");
        payment.setToAccount("NL12RABO0123456789");
        payment.setAmount(150.00);
        payment.setProvider("Stripe");
    }

    @Test
    void testPay_Success() {
        // Arrange
        when(paymentRepository.save(any(Payments.class))).thenReturn(payment);

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        assertEquals("payment-uuid-123", paymentId);

        verify(paymentRepository, times(1)).save(any(Payments.class));
    }

    @Test
    void testPay_VerifyPaymentDetails() {
        // Arrange
        when(paymentRepository.save(any(Payments.class))).thenAnswer(invocation -> {
            Payments savedPayment = invocation.getArgument(0);

            // Verify the payment object being saved has correct details
            assertEquals("NL91ABNA0417164300", savedPayment.getFromAccount());
            assertEquals("NL12RABO0123456789", savedPayment.getToAccount());
            assertEquals(150.00, savedPayment.getAmount());
            assertEquals("Stripe", savedPayment.getProvider());
            assertNotNull(savedPayment.getCreatedAt());

            return payment;
        });

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        verify(paymentRepository, times(1)).save(any(Payments.class));
    }

    @Test
    void testPay_WithDifferentProvider() {
        // Arrange
        paymentRequestDTO.setProvider("PayPal");
        payment.setProvider("PayPal");
        when(paymentRepository.save(any(Payments.class))).thenReturn(payment);

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        assertEquals("payment-uuid-123", paymentId);

        verify(paymentRepository, times(1)).save(any(Payments.class));
    }

    @Test
    void testPay_WithDifferentAmount() {
        // Arrange
        paymentRequestDTO.setAmount(250.75);
        payment.setAmount(250.75);
        when(paymentRepository.save(any(Payments.class))).thenReturn(payment);

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        assertEquals("payment-uuid-123", paymentId);

        verify(paymentRepository, times(1)).save(any(Payments.class));
    }

    @Test
    void testGetPaymentStatus_Success() {
        // Arrange
        String paymentId = "payment-uuid-123";
        when(paymentRepository.getById(paymentId)).thenReturn(payment);

        // Act
        Payments result = paymentService.getPaymentStatus(paymentId);

        // Assert
        assertNotNull(result);
        assertEquals("payment-uuid-123", result.getId());
        assertEquals("NL91ABNA0417164300", result.getFromAccount());
        assertEquals("NL12RABO0123456789", result.getToAccount());
        assertEquals(150.00, result.getAmount());
        assertEquals("Stripe", result.getProvider());

        verify(paymentRepository, times(1)).getById(paymentId);
    }

    @Test
    void testGetPaymentStatus_WithDifferentId() {
        // Arrange
        String paymentId = "payment-uuid-456";
        Payments differentPayment = new Payments();
        differentPayment.setId(paymentId);
        differentPayment.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        differentPayment.setFromAccount("NL99BANK9876543210");
        differentPayment.setToAccount("NL88BANK1234567890");
        differentPayment.setAmount(300.00);
        differentPayment.setProvider("PayPal");

        when(paymentRepository.getById(paymentId)).thenReturn(differentPayment);

        // Act
        Payments result = paymentService.getPaymentStatus(paymentId);

        // Assert
        assertNotNull(result);
        assertEquals("payment-uuid-456", result.getId());
        assertEquals("NL99BANK9876543210", result.getFromAccount());
        assertEquals("NL88BANK1234567890", result.getToAccount());
        assertEquals(300.00, result.getAmount());
        assertEquals("PayPal", result.getProvider());

        verify(paymentRepository, times(1)).getById(paymentId);
    }

    @Test
    void testPay_MultiplePayments() {
        // Arrange
        Payments payment1 = new Payments();
        payment1.setId("payment-1");
        payment1.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        payment1.setFromAccount("NL91ABNA0417164300");
        payment1.setToAccount("NL12RABO0123456789");
        payment1.setAmount(100.00);
        payment1.setProvider("Stripe");

        Payments payment2 = new Payments();
        payment2.setId("payment-2");
        payment2.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        payment2.setFromAccount("NL91ABNA0417164300");
        payment2.setToAccount("NL99BANK9876543210");
        payment2.setAmount(200.00);
        payment2.setProvider("PayPal");

        PaymentRequestDTO request1 = new PaymentRequestDTO();
        request1.setFromAccount("NL91ABNA0417164300");
        request1.setToAccount("NL12RABO0123456789");
        request1.setAmount(100.00);
        request1.setProvider("Stripe");

        PaymentRequestDTO request2 = new PaymentRequestDTO();
        request2.setFromAccount("NL91ABNA0417164300");
        request2.setToAccount("NL99BANK9876543210");
        request2.setAmount(200.00);
        request2.setProvider("PayPal");

        when(paymentRepository.save(any(Payments.class)))
            .thenReturn(payment1)
            .thenReturn(payment2);

        // Act
        String paymentId1 = paymentService.pay(request1);
        String paymentId2 = paymentService.pay(request2);

        // Assert
        assertNotNull(paymentId1);
        assertNotNull(paymentId2);
        assertEquals("payment-1", paymentId1);
        assertEquals("payment-2", paymentId2);

        verify(paymentRepository, times(2)).save(any(Payments.class));
    }

    @Test
    void testPay_WithZeroAmount() {
        // Arrange
        paymentRequestDTO.setAmount(0.0);
        payment.setAmount(0.0);
        when(paymentRepository.save(any(Payments.class))).thenReturn(payment);

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        verify(paymentRepository, times(1)).save(any(Payments.class));
    }

    @Test
    void testPay_WithLargeAmount() {
        // Arrange
        paymentRequestDTO.setAmount(999999.99);
        payment.setAmount(999999.99);
        when(paymentRepository.save(any(Payments.class))).thenReturn(payment);

        // Act
        String paymentId = paymentService.pay(paymentRequestDTO);

        // Assert
        assertNotNull(paymentId);
        assertEquals("payment-uuid-123", paymentId);
        verify(paymentRepository, times(1)).save(any(Payments.class));
    }
}
