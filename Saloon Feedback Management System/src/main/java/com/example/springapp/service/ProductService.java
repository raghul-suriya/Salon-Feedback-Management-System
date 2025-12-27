package com.example.springapp.service;

import java.util.List;

import com.example.springapp.model.Product;

public interface ProductService {

    Product saveProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    List<Product> getProductsByCategoryName(String categoryName);
    
    Product getProductByName(String productName);

}
