package com.agri.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agri.backend.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Long> {
}