package org.example.favorie.service;

import org.example.favorie.models.Favorie;

import java.util.List;

public interface FavorieService {

    Favorie createfavorie(Favorie favorie);
    List<Favorie> allfavories();
    Favorie favorieById(Long id);
    void deletefavorie(Long id);
    Favorie addFavorie(Long clientId, Long productId);
}
