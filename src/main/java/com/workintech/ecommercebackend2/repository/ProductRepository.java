package com.workintech.ecommercebackend2.repository;

import com.workintech.ecommercebackend2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
