package org.example.orderservice.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="commande")
public class _Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ref;
    private String description;
    private Integer qte_totale;
    private Double price_totale;
    private Boolean state;
    private String city;
    private String country;

    private Long clientId;
    private Long productId;
}
