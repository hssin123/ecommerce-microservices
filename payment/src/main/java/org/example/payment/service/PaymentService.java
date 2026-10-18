package org.example.payment.service;

import org.example.payment.models.Payment;

import java.util.List;

public interface PaymentService {

    Payment createpayment(Payment payment);
    List<Payment> allpayments();
    Payment paymentById(Long id);
    Payment updatepayment(Long id, Payment payment);
    void deletepayment(Long id);
    Payment addPayment(Long clientId, Long productId);
}
