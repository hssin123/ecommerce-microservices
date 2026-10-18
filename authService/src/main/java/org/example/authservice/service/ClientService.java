package org.example.authservice.service;

import org.example.authservice.models.Client;
import org.example.authservice.requests.ClientRequest;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

public interface ClientService {

    void register(ClientRequest clientRequestRequest);


    List<Client> allClients();
    Client clientById(Long id);
    Client updateClient(Long id, ClientRequest clientRequest, MultipartFile image) throws IOException;

    void deleteclient(Long id);
}
