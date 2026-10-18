package org.example.authservice.service.impl;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Provider;
import org.example.authservice.models._Role;
import org.example.authservice.repositories.ProviderRepository;
import org.example.authservice.repositories.TokenRepository;
import org.example.authservice.repositories.UserRepository;
import org.example.authservice.requests.ProviderRequest;
import org.example.authservice.service.ProviderService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Service
@AllArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final StorageServiceImpl storageService;

    private final ProviderRepository providerRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;
    private final TokenRepository tokenRepository;
//    private final MailService mailService;



    public void register(ProviderRequest providerRequest) {
        if (userRepository.findByEmail(providerRequest.getEmail()).isPresent()){
            throw new IllegalArgumentException("This email is already in use.");
        }

        if (userRepository.findByUserName(providerRequest.getUserName()).isPresent()) {
            throw new IllegalArgumentException("This username has been taken.");
        }


        Provider provider = Provider.builder()
                .fullName(providerRequest.getFullName())
                .email(providerRequest.getEmail())
                .userName(providerRequest.getUserName())
                .birthDate(providerRequest.getBirthDate())
                .role(_Role.ROLE_PROVIDER)
                .password(passwordEncoder.encode(providerRequest.getPassword()))
                .isEnabled(true)
                .nomSociete(providerRequest.getNomSociete())
                .build();
            providerRepository.save(provider);

    }




    @Override
    public List<Provider> allProviders() {
        return providerRepository.findAll();
    }

    @Override
    public Provider providerById(Long id) {
        return providerRepository.findById(id).get();
    }

    @Override
    public Provider updateprovider(Long id, ProviderRequest providerRequest, MultipartFile image)throws IOException {
        Provider provider = providerRepository.findById(id).get();
        provider.setNomSociete(providerRequest.getNomSociete());
        provider.setEmail(providerRequest.getEmail());
        provider.setTelephone(providerRequest.getTelephone());
        provider.setAdresse(providerRequest.getAdresse());
        provider.setVille(providerRequest.getVille());
        provider.setCodePostal(providerRequest.getCodePostal());
        provider.setPays(providerRequest.getPays());

        // 🔹 Mise à jour de l’image si une nouvelle est envoyée
        if (image != null && !image.isEmpty()) {

            // 1️⃣ Supprimer l’ancienne image si elle existe


            // 2️⃣ Sauvegarder la nouvelle image
            String fileName = storageService.store(image);
            provider.setImage(fileName);
        }

        return providerRepository.save(provider);
    }

    @Override
    public void deleteprovider(Long id) {
        providerRepository.deleteById(id);
    }
}
