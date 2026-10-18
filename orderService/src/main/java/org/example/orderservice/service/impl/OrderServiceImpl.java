package org.example.orderservice.service.impl;



import org.example.orderservice.clientfeign.ClientFeign;
import org.example.orderservice.clientfeign.ProductFeign;
import org.example.orderservice.dtos.ClientResponse;
import org.example.orderservice.dtos.OrderRequest;
import org.example.orderservice.dtos.ProductResponse;
import org.example.orderservice.models._Order;
import org.example.orderservice.repository.OrderRepository;
import org.example.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class OrderServiceImpl implements OrderService {
    @Autowired
    private  OrderRepository orderRepository;
    @Autowired
    private  ClientFeign clientFeign;
    @Autowired
    private ProductFeign productFeign;

    @Override
    public _Order createorder(OrderRequest order) {
        _Order newOrder = new _Order();
        newOrder.setDescription(order.getDescription());
        newOrder.setRef(order.getRef());
        newOrder.setQte_totale(order.getQte_totale());
        newOrder.setPrice_totale(order.getPrice_totale());
        newOrder.setState(order.getState());
        newOrder.setCity(order.getCity());
        newOrder.setCountry(order.getCountry());

        return orderRepository.save(newOrder);
    }

    @Override
    public List<_Order> allOrders() {
        return orderRepository.findAll();
    }

    @Override
    public _Order orderById(Long id) {
        return orderRepository.findById(id).get();
    }

    @Override
    public _Order updateorder(Long id, OrderRequest orderRequest) {
        _Order order = orderRepository.findById(id).get();
        order.setDescription(orderRequest.getDescription());
        order.setRef(orderRequest.getRef());
        order.setQte_totale(orderRequest.getQte_totale());
        order.setPrice_totale(orderRequest.getPrice_totale());
        order.setState(orderRequest.getState());
        order.setCity(orderRequest.getCity());
        order.setCountry(orderRequest.getCountry());

        return orderRepository.save(order);
    }

    @Override
    public void deleteorder(Long id) {
        orderRepository.deleteById(id);

    }

    @Override
    public _Order addOrder(Long clientId, Long productId) {

        // Vérifier client
        ClientResponse client = clientFeign.getClientById(clientId);
        if (client == null) {
            throw new RuntimeException("Client not found with id: " + clientId);
        }

        // Vérifier produit
        ProductResponse product = productFeign.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        // Créer commande
        _Order order = new _Order();
        order.setClientId(client.getId());
        order.setProductId(product.getId());
        order.setPrice_totale(product.getPrice());
        order.setState(true);

        return orderRepository.save(order);
    }

    public List<_Order> getOrdersByClientId(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }
}
