package org.example.authservice.controllers;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Provider;
import org.example.authservice.requests.ProviderRequest;
import org.example.authservice.requests.SuccessMessageRequest;
import org.example.authservice.service.ProviderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/provider")
@AllArgsConstructor
public class ProviderController {

    private final ProviderService providerService;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody ProviderRequest providerRequest) {
        try {
            providerService.register(providerRequest);
            return ResponseEntity.ok(new SuccessMessageRequest("Provider registered successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/getProvider")
    public List<Provider> getProvider() {
        return providerService.allProviders();
    }

    @GetMapping("/getbyId/{id}")
    public Provider getProviderById(@PathVariable Long id) {
        return providerService.providerById(id);

    }

//    @PutMapping("/updateProvider/{id}")
//    public Provider updateProvider(@PathVariable Long id, @RequestBody ProviderRequest provider) {
//        return providerService.updateprovider(id, provider);
//    }

    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Provider> updateProvider(
            @PathVariable Long id,
            @ModelAttribute ProviderRequest providerRequest,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) throws IOException {

        Provider updated = providerService.updateprovider(id, providerRequest, image);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/deletProvider/{id}")
    public void deleteProvider(@PathVariable Long id) {
        providerService.deleteprovider(id);
    }
}
