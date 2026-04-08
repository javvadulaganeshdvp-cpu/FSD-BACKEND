package com.agri.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agri.backend.entity.User;
import com.agri.backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // Register user
    public User register(User user) {
        return repo.save(user);
    }
}