package org.example.authservice.service.impl;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Client;
import org.example.authservice.models._Role;
import org.example.authservice.repositories.ClientRepository;
import org.example.authservice.repositories.TokenRepository;
import org.example.authservice.repositories.UserRepository;
import org.example.authservice.requests.ClientRequest;
import org.example.authservice.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final StorageServiceImpl storageService;

    private final ClientRepository clientRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;
    private final TokenRepository tokenRepository;
//    private final MailService mailService;


    public void register(ClientRequest clientRequest){

        if (userRepository.findByEmail(clientRequest.getEmail()).isPresent()) {
            throw new IllegalArgumentException("This email is already in use.");
        }

        if (userRepository.findByUserName(clientRequest.getUserName()).isPresent()) {
            throw new IllegalArgumentException("This username has been taken.");
        }


        Client client = Client.builder()
              .fullName(clientRequest.getFullName())
                .email(clientRequest.getEmail())
                .userName(clientRequest.getUserName())
                .birthDate(clientRequest.getBirthDate())
                .role(_Role.ROLE_CLIENT)
                .password(passwordEncoder.encode(clientRequest.getPassword()))
                .isEnabled(true)
                .build();
        clientRepository.save(client);
    }


    @Override
    public List<Client> allClients() {
        return clientRepository.findAll();
    }

//    public Client clientById(Long id) {
//        return clientRepository.findById(id)
//                .orElseThrow(() -> new ResponseStatusException(
//                        HttpStatus.NOT_FOUND,
//                        "Client introuvable avec id : " + id
//                ));
//    }


    @Override
    public Client clientById(Long id) {
        return clientRepository.findById(id).get();
    }

//    @Override
//    public Client updateClient(Long id, ClientRequest clientRequest, MultipartFile image) throws IOException {
//
//        Client client = clientRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Client not found"));
//
//        // 🔹 Mise à jour des infos
//        client.setEmail(clientRequest.getEmail());
//        client.setTelephone(clientRequest.getTelephone());
//        client.setAdresse(clientRequest.getAdresse());
//        client.setVille(clientRequest.getVille());
//        client.setCodePostal(clientRequest.getCodePostal());
//
//        // 🔹 Mise à jour de l’image si une nouvelle est envoyée
//        if (image != null && !image.isEmpty()) {
//
//            // 1️⃣ Supprimer l’ancienne image si elle existe
//
//
//            // 2️⃣ Sauvegarder la nouvelle image
//            String fileName = storageService.store(image);
//            client.setImage(fileName);
//        }
//
//        return clientRepository.save(client);
//    }

    @Override
    public Client updateClient(
            Long id,
            ClientRequest clientRequest,
            MultipartFile image
    ) throws IOException {

        // 1️⃣ Vérifier l'existence du client
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        // 2️⃣ Mise à jour des informations (null-safe)
        if (clientRequest.getEmail() != null) {
            client.setEmail(clientRequest.getEmail());
        }

        if (clientRequest.getTelephone() != null) {
            client.setTelephone(clientRequest.getTelephone());
        }

        if (clientRequest.getAdresse() != null) {
            client.setAdresse(clientRequest.getAdresse());
        }

        if (clientRequest.getVille() != null) {
            client.setVille(clientRequest.getVille());
        }

        if (clientRequest.getCodePostal() != null) {
            client.setCodePostal(clientRequest.getCodePostal());
        }

        // 3️⃣ Mise à jour de l'image (OPTIONNELLE)
        if (image != null && !image.isEmpty()) {

            // 🔴 Supprimer l'ancienne image si elle existe
            if (client.getImage() != null) {
                storageService.delete(client.getImage());
            }

            // 🟢 Sauvegarder la nouvelle image
            String fileName = storageService.store(image);
            client.setImage(fileName);
        }

        // 4️⃣ Sauvegarde
        return clientRepository.save(client);
    }





    @Override
    public void deleteclient(Long id) {

      clientRepository.deleteById(id);
    }
}
