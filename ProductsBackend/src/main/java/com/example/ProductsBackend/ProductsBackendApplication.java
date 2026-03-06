package com.example.ProductsBackend;

import com.example.ProductsBackend.dto.Category;
import com.example.ProductsBackend.entity.Products;
import com.example.ProductsBackend.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class ProductsBackendApplication implements CommandLineRunner {
    @Autowired
    private ProductsRepository productsRepository;

	public static void main(String[] args) {
		SpringApplication.run(ProductsBackendApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        List<Products> moreProducts = List.of(

                // ELECTRONICS
                new Products(0,"MacBook Air M2","Apple lightweight laptop",
                        "https://images.unsplash.com/photo-1517336714731-489689fd1ca8",
                        105000,6,Category.ELECTRONICS,4.9),

                new Products(0,"iPad Pro","Apple tablet device",
                        "https://images.unsplash.com/photo-1542751371-adc38448a05e",
                        82000,9,Category.ELECTRONICS,4.7),

                new Products(0,"Smart Watch","Fitness tracking smartwatch",
                        "https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b",
                        12999,15,Category.ELECTRONICS,4.4),

                new Products(0,"Bluetooth Speaker","Portable wireless speaker",
                        "https://images.unsplash.com/photo-1585386959984-a41552231658",
                        3499,20,Category.ELECTRONICS,4.3),


                // CLOTHES
                new Products(0,"Formal Shirt","Men office formal shirt",
                        "https://images.unsplash.com/photo-1603252109303-2751441dd157",
                        1599,35,Category.CLOTHES,4.2),

                new Products(0,"Women Saree","Traditional silk saree",
                        "https://images.unsplash.com/photo-1610030469983-98e550d6193c",
                        3999,18,Category.CLOTHES,4.5),

                new Products(0,"Casual Jacket","Stylish casual jacket",
                        "https://images.unsplash.com/photo-1520975954732-35dd22299614",
                        2499,22,Category.CLOTHES,4.3),

                new Products(0,"Track Pants","Comfort sports track pants",
                        "https://images.unsplash.com/photo-1503341455253-b2e723bb3dbb",
                        1199,30,Category.CLOTHES,4.1),


                // FOOTWEAR
                new Products(0,"Running Sneakers","Lightweight running sneakers",
                        "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a",
                        4599,14,Category.FOOTWEAR,4.6),

                new Products(0,"Leather Boots","Men leather ankle boots",
                        "https://images.unsplash.com/photo-1608256246200-53e635b5b65f",
                        5599,10,Category.FOOTWEAR,4.4),

                new Products(0,"Flip Flops","Casual summer flip flops",
                        "https://images.unsplash.com/photo-1603487742131-4160ec999306",
                        699,40,Category.FOOTWEAR,4.0),

                new Products(0,"Women Heels","Elegant high heels",
                        "https://images.unsplash.com/photo-1593032465171-8d8d2d2a0d8f",
                        2999,16,Category.FOOTWEAR,4.3),


                // FASHION
                new Products(0,"Gold Necklace","Elegant gold necklace",
                        "https://images.unsplash.com/photo-1602173574767-37ac01994b2a",
                        15999,5,Category.FASHION,4.6),

                new Products(0,"Silver Bracelet","Stylish silver bracelet",
                        "https://images.unsplash.com/photo-1611591437281-460bfbe1220a",
                        2499,12,Category.FASHION,4.3),

                new Products(0,"Designer Belt","Premium leather belt",
                        "https://images.unsplash.com/photo-1593030103066-0093718efeb9",
                        1799,20,Category.FASHION,4.2),

                new Products(0,"Fashion Cap","Trendy streetwear cap",
                        "https://images.unsplash.com/photo-1521369909029-2afed882baee",
                        899,25,Category.FASHION,4.1),


                // BOOKS
                new Products(0,"Deep Work","Focus and productivity book",
                        "https://images.unsplash.com/photo-1512820790803-83ca734da794",
                        699,30,Category.BOOKS,4.7),

                new Products(0,"Think and Grow Rich","Classic success book",
                        "https://images.unsplash.com/photo-1544947950-fa07a98d237f",
                        499,45,Category.BOOKS,4.6),

                new Products(0,"Design Patterns","Software architecture book",
                        "https://images.unsplash.com/photo-1516979187457-637abb4f9353",
                        899,20,Category.BOOKS,4.5),

                new Products(0,"Algorithms Book","Data structures and algorithms",
                        "https://images.unsplash.com/photo-1481627834876-b7833e8f5570",
                        999,15,Category.BOOKS,4.6)
        );
        productsRepository.saveAll(moreProducts);

//        List<Products> products = List.of(
//
//                // ELECTRONICS
//                new Products(0,"iPhone 15","Apple smartphone",
//                        "https://images.unsplash.com/photo-1592750475338-74b7b21085ab",
//                        79999,10,Category.ELECTRONICS,4.8),
//
//                new Products(0,"Samsung Galaxy S23","Samsung flagship phone",
//                        "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf",
//                        69999,12,Category.ELECTRONICS,4.6),
//
//                new Products(0,"Sony Headphones","Noise cancelling headphones",
//                        "https://images.unsplash.com/photo-1518444028785-8fbcd101ebb9",
//                        9999,20,Category.ELECTRONICS,4.5),
//
//                new Products(0,"Dell Laptop","Dell Inspiron laptop",
//                        "https://images.unsplash.com/photo-1517336714731-489689fd1ca8",
//                        65000,8,Category.ELECTRONICS,4.4),
//
//
//                // CLOTHES
//                new Products(0,"Men T-Shirt","Cotton casual t-shirt",
//                        "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab",
//                        799,50,Category.CLOTHES,4.2),
//
//                new Products(0,"Women Kurti","Traditional cotton kurti",
//                        "https://images.unsplash.com/photo-1585487000160-6ebcfceb0d03",
//                        1299,30,Category.CLOTHES,4.3),
//
//                new Products(0,"Men Jeans","Slim fit denim jeans",
//                        "https://images.unsplash.com/photo-1542272604-787c3835535d",
//                        1999,25,Category.CLOTHES,4.1),
//
//                new Products(0,"Hoodie","Winter hoodie",
//                        "https://images.unsplash.com/photo-1556821840-3a63f95609a7",
//                        1499,18,Category.CLOTHES,4.4),
//
//
//                // FOOTWEAR
//                new Products(0,"Nike Running Shoes","Comfort running shoes",
//                        "https://images.unsplash.com/photo-1542291026-7eec264c27ff",
//                        4999,15,Category.FOOTWEAR,4.7),
//
//                new Products(0,"Adidas Sneakers","Stylish sneakers",
//                        "https://images.unsplash.com/photo-1600185365483-26d7a4cc7519",
//                        4599,20,Category.FOOTWEAR,4.5),
//
//                new Products(0,"Puma Sports Shoes","Sports training shoes",
//                        "https://images.unsplash.com/photo-1608231387042-66d1773070a5",
//                        3999,17,Category.FOOTWEAR,4.4),
//
//                new Products(0,"Bata Formal Shoes","Office formal shoes",
//                        "https://images.unsplash.com/photo-1549298916-b41d501d3772",
//                        2999,14,Category.FOOTWEAR,4.2),
//
//
//                // FASHION
//                new Products(0,"RayBan Sunglasses","UV protection sunglasses",
//                        "https://images.unsplash.com/photo-1511499767150-a48a237f0083",
//                        5999,10,Category.FASHION,4.6),
//
//                new Products(0,"Fossil Watch","Premium analog watch",
//                        "https://images.unsplash.com/photo-1523275335684-37898b6baf30",
//                        8999,7,Category.FASHION,4.7),
//
//                new Products(0,"Leather Wallet","Men leather wallet",
//                        "https://images.unsplash.com/photo-1627123424574-724758594e93",
//                        1499,22,Category.FASHION,4.3),
//
//                new Products(0,"Handbag","Women stylish handbag",
//                        "https://images.unsplash.com/photo-1584917865442-de89df76afd3",
//                        2499,16,Category.FASHION,4.4),
//
//
//                // BOOKS
//                new Products(0,"Clean Code","Software development book",
//                        "https://images.unsplash.com/photo-1512820790803-83ca734da794",
//                        799,40,Category.BOOKS,4.9),
//
//                new Products(0,"Atomic Habits","Self improvement book",
//                        "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c",
//                        599,35,Category.BOOKS,4.8),
//
//                new Products(0,"Java Programming","Learn Java fundamentals",
//                        "https://images.unsplash.com/photo-1516979187457-637abb4f9353",
//                        699,28,Category.BOOKS,4.5),
//
//                new Products(0,"Spring Boot Guide","Spring Boot development guide",
//                        "https://images.unsplash.com/photo-1481627834876-b7833e8f5570",
//                        899,20, Category.BOOKS,4.6)
//        );
//        productsRepository.saveAll(products);
    }
}
