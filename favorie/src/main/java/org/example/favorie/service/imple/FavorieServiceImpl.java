package org.example.favorie.service.imple;


import org.example.favorie.clientfeign.ClientFeign;
import org.example.favorie.clientfeign.ProductFeign;
import org.example.favorie.dtos.ClientResponse;
import org.example.favorie.dtos.ProductResponse;
import org.example.favorie.models.Favorie;
import org.example.favorie.reposirtory.FavorieRepository;
import org.example.favorie.service.FavorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import java.util.List;

@Service
public class FavorieServiceImpl implements FavorieService {

    @Autowired
    private  FavorieRepository favorieRepository;
    @Autowired
    private ClientFeign clientFeign;
    @Autowired
    private ProductFeign productFeign;

    @Override
    public Favorie createfavorie(Favorie favorie) {

        return favorieRepository.save(favorie);
    }

    @Override
    public List<Favorie> allfavories() {
        return favorieRepository.findAll();
    }

    @Override
    public Favorie favorieById(Long id) {
        return favorieRepository.findById(id).get();
    }



    @Override
    public void deletefavorie(Long id) {
        favorieRepository.deleteById(id);

    }


    public Favorie addFavorie(Long clientId, Long productId) {

        // Vérifier si le client existe (appel Feign)
        ClientResponse client = clientFeign.getClientById(clientId);
        if (client == null) {
            throw new RuntimeException("Client not found with id: " + clientId);
        }

        // Vérifier si le produit existe (appel Feign)
        ProductResponse product = productFeign.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        // Créer l'objet Favorie
        Favorie favorie = new Favorie();
        favorie.setClientId(clientId);
        favorie.setProductId(productId);
        favorie.setDateAdded(LocalDate.now()); // si tu as une date

        // Sauvegarder dans la DB
        return favorieRepository.save(favorie);
    }

}
