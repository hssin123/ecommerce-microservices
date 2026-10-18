package org.example.favorie.reposirtory;

import org.example.favorie.models.Favorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavorieRepository extends JpaRepository<Favorie, Long> {
}
