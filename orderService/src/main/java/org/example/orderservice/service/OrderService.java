package org.example.orderservice.service;

import org.example.orderservice.dtos.OrderRequest;
import org.example.orderservice.models._Order;

import java.util.List;


public interface OrderService {
    _Order createorder(OrderRequest order);
    List<_Order> allOrders();
    _Order orderById(Long id);
    _Order updateorder(Long id, OrderRequest orderRequest);
    void deleteorder(Long id);
    _Order addOrder(Long clientId, Long productId);
    List<_Order> getOrdersByClientId(Long clientId);
}
