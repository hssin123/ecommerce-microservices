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
public class DriverRequest {

    private String adress;
    private String phone_number;
    private String city;
    private int total_deliveries;

    private String fullName;
    private String email;
    private LocalDate birthDate;
    private String userName;
    private String password;
}
