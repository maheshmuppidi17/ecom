package com.example.ecom.controller;

import com.example.ecom.contrller.ProductController;
import com.example.ecom.dto.AppResponseDto;
import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.model.Product;
import com.example.ecom.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    @Test
    void testAddProduct() {
        ProductRequest request = new ProductRequest();
        ProductResponse response = new ProductResponse(); // mock response

        when(productService.addProduct(request)).thenReturn(response);

        ResponseEntity<AppResponseDto> result = productController.addProduct(request);

        assertEquals(201, result.getStatusCodeValue());
        assertNotNull(result.getBody());
        assertEquals("product added successfully", result.getBody().getMessage());
        assertEquals(1001, result.getBody().getStatusCode());
        assertEquals(response, result.getBody().getData());

        verify(productService, times(1)).addProduct(request);
    }

    @Test
    void testSearchProduct() {
        String searchKeyword = "eco";
        Product product1 = new Product();
        Product product2 = new Product();
        List<Product> mockProducts = Arrays.asList(product1, product2);

        when(productService.searchProduct(searchKeyword)).thenReturn(mockProducts);

        ResponseEntity<AppResponseDto> result = productController.searchProduct(searchKeyword);

        assertEquals(200, result.getStatusCodeValue());
        assertNotNull(result.getBody());
        assertEquals("product searched perfectly", result.getBody().getMessage());
        assertEquals(1001, result.getBody().getStatusCode());
        assertEquals(mockProducts, result.getBody().getData());

        verify(productService, times(1)).searchProduct(searchKeyword);
    }

    @Test
    void testGetAllProducts() {
        Product product1 = new Product();
        Product product2 = new Product();
        List<Product> mockProducts = Arrays.asList(product1, product2);

        when(productService.getAllProducts()).thenReturn(mockProducts);

        ResponseEntity<List<Product>> result = productController.getAllProducts();

        assertEquals(200, result.getStatusCodeValue());
        assertEquals(mockProducts, result.getBody());

        verify(productService, times(1)).getAllProducts();
    }
}
