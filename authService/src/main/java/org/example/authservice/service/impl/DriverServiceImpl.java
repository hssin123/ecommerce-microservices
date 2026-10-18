package org.example.authservice.service.impl;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Driver;
import org.example.authservice.models._Role;
import org.example.authservice.repositories.DriverRepository;
import org.example.authservice.repositories.TokenRepository;
import org.example.authservice.repositories.UserRepository;
import org.example.authservice.requests.DriverRequest;
import org.example.authservice.service.DriverService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@AllArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final StorageServiceImpl storageService;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;
    private final TokenRepository tokenRepository;
//    private final MailService mailService;



    @Override
    public void register(DriverRequest driverRequest) {
        if (userRepository.findByEmail(driverRequest.getEmail()).isPresent()){
            throw new IllegalArgumentException("This email is already in use.");
        }

        if (userRepository.findByUserName(driverRequest.getUserName()).isPresent()) {
            throw new IllegalArgumentException("This username has been taken.");
        }


        Driver driver = Driver.builder()
                .fullName(driverRequest.getFullName())
                .email(driverRequest.getEmail())
                .userName(driverRequest.getUserName())
                .birthDate(driverRequest.getBirthDate())
                .role(_Role.ROLE_DRIEVER)
                .password(passwordEncoder.encode(driverRequest.getPassword()))
                .isEnabled(true)
                .build();

                driverRepository.save(driver);
    }



    @Override
    public List<Driver> allDrivers() {
        return driverRepository.findAll();
    }

    @Override
    public Driver driverById(Long id) {
        return driverRepository.findById(id).get();
    }

    @Override
    public Driver updatedriver(Long id, DriverRequest driverRequest, MultipartFile image)throws IOException {
        Driver driver = driverRepository.findById(id).get();
        driver.setPhone_number(driverRequest.getPhone_number());
        driver.setCity(driverRequest.getCity());
        driver.setTotal_deliveries(driverRequest.getTotal_deliveries());

        // 🔹 Mise à jour de l’image si une nouvelle est envoyée
        if (image != null && !image.isEmpty()) {

            // 1️⃣ Supprimer l’ancienne image si elle existe


            // 2️⃣ Sauvegarder la nouvelle image
            String fileName = storageService.store(image);
            driver.setImage(fileName);
        }
        return driverRepository.save(driver);
    }

    @Override
    public void deletedriver(Long id) {
        driverRepository.deleteById(id);

    }
}
