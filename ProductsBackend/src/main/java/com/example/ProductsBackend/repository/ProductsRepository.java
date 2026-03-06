package com.example.ProductsBackend.repository;

import com.example.ProductsBackend.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductsRepository extends JpaRepository<Products,Integer> {
    Optional<List<Products>> getProductsByCategory(String category);
}
