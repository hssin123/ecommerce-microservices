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
public class UserRequest {

    private String fullName;
    private String email;
    private LocalDate birthDate;
    private String userName;
    private String password;
    private boolean isEnabled;
}
