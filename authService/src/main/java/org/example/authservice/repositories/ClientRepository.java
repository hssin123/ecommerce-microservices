package org.example.authservice.repositories;

import org.example.authservice.models.Client;


import org.springframework.data.jpa.repository.JpaRepository;



public interface ClientRepository extends JpaRepository<Client,Long> {

}
