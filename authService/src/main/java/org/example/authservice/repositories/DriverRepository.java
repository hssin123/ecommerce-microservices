package org.example.authservice.repositories;


import org.example.authservice.models.Driver;

import org.springframework.data.jpa.repository.JpaRepository;



public interface DriverRepository extends JpaRepository<Driver, Long> {



}
