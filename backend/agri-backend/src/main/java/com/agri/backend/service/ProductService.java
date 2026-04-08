package com.agri.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agri.backend.entity.Product;
import com.agri.backend.entity.User;
import com.agri.backend.repository.ProductRepository;
import com.agri.backend.repository.UserRepository;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    // Save product with farmer
    public Product saveProduct(Product product, Long farmerId) {

        User farmer = userRepo.findById(farmerId).orElse(null);

        product.setFarmer(farmer);

        return productRepo.save(product);
    }

    public List<Product> getAll() {
        return productRepo.findAll();
    }
}