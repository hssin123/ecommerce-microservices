package org.example.authservice.service;

import org.example.authservice.models.Provider;
import org.example.authservice.requests.ProviderRequest;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

public interface ProviderService {

    void register(ProviderRequest providerRequest);



    List<Provider> allProviders();
    Provider providerById(Long id);
    Provider updateprovider(Long id, ProviderRequest providerRequest, MultipartFile image) throws IOException;
    void deleteprovider(Long id);
}
