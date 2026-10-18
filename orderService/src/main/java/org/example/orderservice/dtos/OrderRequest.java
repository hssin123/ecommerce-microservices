package org.example.orderservice.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    private String ref;
    private String description;
    private Integer qte_totale;
    private Double price_totale;
    private Boolean state;
    private String city;
    private String country;

}
