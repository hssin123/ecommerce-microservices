package org.example.orderservice.repository;

import org.example.orderservice.models._Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository <_Order, Long> {

    List<_Order> findByClientId(Long clientId);
}
