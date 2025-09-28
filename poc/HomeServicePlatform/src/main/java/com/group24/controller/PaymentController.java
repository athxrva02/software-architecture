package com.group24.controller;

import com.group24.utils.CommonResponse;
import com.group24.dto.PaymentRequestDTO;
import com.group24.service.payments.core.PaymentService;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;

import static com.group24.utils.Constants.ERROR;
import static com.group24.utils.Constants.SUCCESS;

@RestController
@RequestMapping("/pay")
@Log4j2
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @GetMapping("/{paymentId}")
    public CommonResponse details(@PathVariable("paymentId") String paymentId) {
        try {
            return new CommonResponse(SUCCESS, paymentService.getPaymentStatus(paymentId), "Payment Details Fetched");
        } catch (Exception e) {
            log.error("Error while getting payment status: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error while getting payment status: " + e.getMessage());
        }
    }

    @PostMapping("")
    public CommonResponse createPayment(@RequestBody PaymentRequestDTO payment) {
        try {
            return new CommonResponse(SUCCESS, paymentService.pay(payment), "Payment processed successfully");
        } catch (Exception e) {
            log.error("Error while creating payment: {} ", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error while creating payment: " + e.getMessage());
        }
    }
}
