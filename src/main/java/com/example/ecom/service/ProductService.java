package com.example.ecom.service;

import java.util.List;

import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.model.Product;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> searchProduct(String keyword);
    ProductResponse addProduct(ProductRequest productRequest);
}