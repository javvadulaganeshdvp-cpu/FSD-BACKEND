package com.agri.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agri.backend.entity.Orders;
import com.agri.backend.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/{buyerId}/{productId}/{quantity}")
    public Orders placeOrder(@PathVariable Long buyerId,
                             @PathVariable Long productId,
                             @PathVariable int quantity) {

        return service.placeOrder(buyerId, productId, quantity);
    }
}