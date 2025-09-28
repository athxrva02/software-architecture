package com.group24.service.payments.core;

import com.group24.dto.PaymentRequestDTO;
import com.group24.entity.Payments;
import org.springframework.stereotype.Service;

@Service
public interface PaymentService {
    String pay(PaymentRequestDTO payment);
    Payments getPaymentStatus(String paymentId);
}
