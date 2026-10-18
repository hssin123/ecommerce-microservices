package org.example.authservice.controllers;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Client;
import org.example.authservice.requests.ClientRequest;
import org.example.authservice.requests.SuccessMessageRequest;
import org.example.authservice.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/client")
@AllArgsConstructor
@CrossOrigin(origins = "*")

public class ClientController {

    private final ClientService clientService;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody ClientRequest clientRequest) {
        try {
            clientService.register(clientRequest);
            return ResponseEntity.ok(new SuccessMessageRequest("Client registered successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/getClient")
    public List<Client> getClient() {
        return clientService.allClients();
    }


//    @GetMapping("/getbyId/{id}")
//    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
//        Client client = clientService.clientById(id);
//        return ResponseEntity.ok(client);
//    }


    @GetMapping("/getbyId/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.clientById(id);

    }

//    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<Client> updateClient(
//            @PathVariable Long id,
//            @ModelAttribute ClientRequest clientRequest,
//            @RequestPart(value = "image", required = false) MultipartFile image
//    ) throws IOException {
//
//        Client updated = clientService.updateClient(id, clientRequest, image);
//        return ResponseEntity.ok(updated);
//    }

    @PutMapping(
            value = "/update/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Client> updateClient(
            @PathVariable Long id,
            @ModelAttribute ClientRequest clientRequest,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) throws IOException {

        return ResponseEntity.ok(
                clientService.updateClient(id, clientRequest, image)
        );
    }


    @DeleteMapping("/deletClient/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteclient(id);
    }
}
