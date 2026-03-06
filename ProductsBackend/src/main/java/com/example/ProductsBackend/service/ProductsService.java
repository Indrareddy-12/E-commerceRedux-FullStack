package com.example.ProductsBackend.service;

import com.example.ProductsBackend.entity.Products;
import com.example.ProductsBackend.repository.ProductsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductsService {

    private final ProductsRepository productsRepository;

    public List<Products> getAllProducts(){
         return productsRepository.findAll();
    }
}
