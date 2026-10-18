package org.example.orderservice.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientResponse {
    private Long id;
    private String telephone;
    private String adresse;
    private String ville;
    private String codePostal;
    private String image;
}
