package org.example.payment.service.Imple;


import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.example.payment.clientfeign.ClientFeign;
import org.example.payment.clientfeign.ProductFeign;
import org.example.payment.dtos.ClientResponse;
import org.example.payment.dtos.ProductResponse;
import org.example.payment.models.Payment;
import org.example.payment.repository.PaymentRepository;
import org.example.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ClientFeign clientFeign;

    @Autowired
    private ProductFeign productFeign;





    @Override
    public Payment createpayment(Payment payment) {
        
        return paymentRepository.save(payment);
    }

    @Override
    public List<Payment> allpayments() {
        
        return paymentRepository.findAll();
    }

    @Override
    public Payment paymentById(Long id) {
        
        return paymentRepository.findById(id).get();
    }

    @Override
    public Payment updatepayment(Long id, Payment payment) {
        Payment existingPayment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        // Mise à jour des champs
        existingPayment.setClientId(payment.getClientId());
        existingPayment.setProductId(payment.getProductId());
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setStatus(payment.getStatus());
        existingPayment.setDatePayment(payment.getDatePayment()); // yyyy/MM/dd

        return paymentRepository.save(existingPayment);
    }


    @Override
    public void deletepayment(Long id) {

        paymentRepository.deleteById(id);
    }

    @Override
    public Payment addPayment(Long clientId, Long productId) {

        // 1️⃣ Vérifier que le client existe
        ClientResponse client = clientFeign.getClientById(clientId);
        if (client == null) {
            throw new RuntimeException("Client not found with id: " + clientId);
        }

        // 2️⃣ Vérifier que le produit existe
        ProductResponse product = productFeign.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        double price = product.getPrice();

        // 3️⃣ Vérifier le prix minimum Stripe (0.50 USD pour exemple)
        if (price < 0.50) {
            throw new RuntimeException("Product price too low for Stripe: " + price);
        }

        // 4️⃣ Créer le Payment interne (status PENDING)
        Payment payment = new Payment();
        payment.setClientId(clientId);
        payment.setProductId(productId);
        payment.setAmount(price);
        payment.setStatus("PENDING");
        payment.setDatePayment(LocalDate.now());

        Payment savedPayment = paymentRepository.save(payment);

        try {
            // 5️⃣ Créer le PaymentIntent Stripe
            long amountInCents = Math.round(price * 100); // convertir en cents

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amountInCents)
                    .setCurrency("usd") // à adapter selon ta devise
                    .putMetadata("paymentId", savedPayment.getId().toString())
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            // 6️⃣ Sauvegarder les informations Stripe dans le Payment
            savedPayment.setStripeClientSecret(intent.getClientSecret());
            savedPayment.setStripePaymentIntentId(intent.getId());

            // 7️⃣ Retourner le Payment avec le client_secret
            return paymentRepository.save(savedPayment);

        } catch (Exception e) {
            e.printStackTrace(); // pour debug
            throw new RuntimeException("Stripe payment creation failed: " + e.getMessage());
        }
    }




}
