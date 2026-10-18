package org.example.authservice.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Provider extends _User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomSociete;
    private String contactPrincipal;
    private String telephone;
    private String adresse;
    private String ville;
    private String codePostal;
    private String pays;
    private String image;

}
