package org.example.favorie.controllers;


import lombok.AllArgsConstructor;
import org.example.favorie.models.Favorie;
import org.example.favorie.service.FavorieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorie")
@AllArgsConstructor
public class FavorieController {
    
    private FavorieService favorieService;

    @PostMapping("/addFavorie")
    public Favorie addFavorie(@RequestBody Favorie favorie) {
        return favorieService.createfavorie(favorie);
    }

    @GetMapping("/getFavorie")
    public List<Favorie> getFavorie() {
        return favorieService.allfavories();
    }

    @GetMapping("/getbyId/{id}")
    public Favorie getFavorieById(@PathVariable Long id) {
        return favorieService.favorieById(id);
    }


    @DeleteMapping("/deletFavorie/{id}")
    public void deleteFavorie(@PathVariable Long id) {
        favorieService.deletefavorie(id);
    }

    @PostMapping("/savefavorie/{clientId}/{productId}")
    public Favorie saveFavorie(@PathVariable Long clientId, @PathVariable Long productId) {
        return favorieService.addFavorie(clientId,productId);
    }
}
