package org.example.payment.controllers;


import lombok.AllArgsConstructor;
import org.example.payment.dtos.PaymentRequest;
import org.example.payment.models.Payment;
import org.example.payment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
@AllArgsConstructor
public class PaymentController {
    
    
    private PaymentService paymentService;

    @PostMapping("/addPayment")
    public Payment addPayment(@RequestBody Payment payment) {
        return paymentService.createpayment(payment);
    }

    @GetMapping("/getPayment")
    public List<Payment> getPayment() {
        return paymentService.allpayments();
    }

    @GetMapping("/getbyId/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.paymentById(id);
    }


    @PutMapping("/updatePayment/{id}")
    public Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        return paymentService.updatepayment(id, payment);
    }

    @DeleteMapping("/deletPayment/{id}")
    public void deletePayment(@PathVariable Long id) {
        paymentService.deletepayment(id);
    }

    @PostMapping("/paymentstripe")
    public Payment savePayment(@RequestBody PaymentRequest request) {
        return paymentService.addPayment(request.getClientId(), request.getProductId());
    }

}
