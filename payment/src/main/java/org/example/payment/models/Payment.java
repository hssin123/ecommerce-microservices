package org.example.payment.models;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private String status; // ex: "PENDING", "SUCCESS", "FAILED"

    private Long clientId;
    private Long productId;


    private String stripePaymentIntentId;
    private String stripeClientSecret;


    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate datePayment;
}
