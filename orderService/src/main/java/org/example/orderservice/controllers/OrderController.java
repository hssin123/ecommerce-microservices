package org.example.orderservice.controllers;


import lombok.AllArgsConstructor;
import org.example.orderservice.dtos.OrderRequest;
import org.example.orderservice.models._Order;
import org.example.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/addOrder")
    public _Order addOrder(@RequestBody OrderRequest order) {
        return orderService.createorder(order);
    }

    @GetMapping("/getOrder")
    public List<_Order> getOrder() {
        return orderService.allOrders();
    }

    @GetMapping("/getbyId/{id}")
    public _Order getOrderById(@PathVariable Long id) {
        return orderService.orderById(id);
    }

    @PutMapping("/updateOrder/{id}")
    public _Order updateOrder(@PathVariable Long id, @RequestBody OrderRequest order) {
        return orderService.updateorder(id, order);
    }

    @DeleteMapping("/deletOrder/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteorder(id);
    }

    @PostMapping("/saveorder/{clientId}/{productId}")
    public _Order saveOrder(@PathVariable Long clientId, @PathVariable Long productId) {
        return orderService.addOrder(clientId,productId);
    }

    @GetMapping("/client/{clientId}")
    public List<_Order> getOrdersByClientId(@PathVariable Long clientId) {
        return orderService.getOrdersByClientId(clientId);
    }

}
