package com.example.ProductsBackend.entity;

import com.example.ProductsBackend.dto.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Products {

    @Id
    @SequenceGenerator(name = "product_seq",allocationSize = 1,initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "product_seq")
    private int productId;
    private String productName;
    private String description;
    //add dummy image as per the category
    private String image;
    private double price;
    private int quantity;
    @Enumerated(EnumType.STRING)
    private Category category;
    private double rating;

}
