package com.agri.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.agri.backend.entity.Product;
import com.agri.backend.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // Add product with farmer ID
    @PostMapping("/{farmerId}")
    public Product addProduct(@RequestBody Product product,
                             @PathVariable Long farmerId) {
        return service.saveProduct(product, farmerId);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAll();
    }
}