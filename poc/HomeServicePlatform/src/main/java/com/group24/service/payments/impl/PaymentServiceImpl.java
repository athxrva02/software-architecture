package com.group24.service.payments.impl;

import com.group24.dto.PaymentRequestDTO;
import com.group24.entity.Payments;
import com.group24.repository.PaymentRepository;
import com.group24.service.payments.core.PaymentService;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public String pay(PaymentRequestDTO payment) {
        return paymentRepository.save(
                new Payments("", Timestamp.valueOf(LocalDateTime.now()),
                        payment.getFromAccount(), payment.getToAccount(),
                        payment.getAmount(), payment.getProvider())
                ).getId();
    }

    @Override
    public Payments getPaymentStatus(String paymentId) {
        return paymentRepository.getById(paymentId);
    }
}
