package org.example.authservice.repositories;

import org.example.authservice.models.Provider;



import org.springframework.data.jpa.repository.JpaRepository;



public interface ProviderRepository extends JpaRepository<Provider, Long> {


}
