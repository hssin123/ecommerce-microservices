package org.example.authservice.requests;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequest {



//    private String telephone;
//    private String adresse;
//    private String ville;
//    private String codePostal;

    private String telephone;
    private String adresse;
    private String ville;
    private String codePostal;
    //private LocalDate birthDate;


    private String fullName;
    private String email;
    private LocalDate birthDate;
    private String userName;
    private String password;
}
