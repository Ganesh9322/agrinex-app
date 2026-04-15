package com.agrinexbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agrinexbackend.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}