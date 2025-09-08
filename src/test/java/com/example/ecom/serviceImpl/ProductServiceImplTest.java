package com.example.ecom.serviceImpl;

import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.model.Product;
import com.example.ecom.repo.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void testAddProduct_Success() {
        ProductRequest request = new ProductRequest();
        request.setName("EcoBottle");

        Product savedProduct = new Product();
        savedProduct.setName("EcoBottle");

        when(productRepository.findByName("EcoBottle")).thenReturn(Optional.empty());
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponse response = productService.addProduct(request);

        assertNotNull(response);
        assertEquals("EcoBottle", response.getName());
        verify(productRepository).findByName("EcoBottle");
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void testAddProduct_AlreadyExists() {
        ProductRequest request = new ProductRequest();
        request.setName("EcoBottle");

        Product existingProduct = new Product();
        existingProduct.setName("EcoBottle");

        when(productRepository.findByName("EcoBottle")).thenReturn(Optional.of(existingProduct));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.addProduct(request);
        });

        assertEquals("Product already exists", exception.getMessage());
        verify(productRepository).findByName("EcoBottle");
        verify(productRepository, never()).save(any());
    }

    @Test
    void testSearchProduct_WithKeyword_Success() {
        String keyword = "Eco";
        Product product1 = new Product();
        Product product2 = new Product();
        List<Product> products = Arrays.asList(product1, product2);

        when(productRepository.findByNameContainingIgnoreCase(keyword)).thenReturn(products);

        List<Product> result = productService.searchProduct(keyword);

        assertEquals(2, result.size());
        verify(productRepository).findByNameContainingIgnoreCase(keyword);
    }

    @Test
    void testSearchProduct_WithKeyword_NotFound() {
        String keyword = "NonExistent";

        when(productRepository.findByNameContainingIgnoreCase(keyword)).thenReturn(Collections.emptyList());

        NoSuchElementException exception = assertThrows(NoSuchElementException.class, () -> {
            productService.searchProduct(keyword);
        });

        assertEquals("The searched product 'NonExistent' is not available.", exception.getMessage());
        verify(productRepository).findByNameContainingIgnoreCase(keyword);
    }

    @Test
    void testSearchProduct_WithoutKeyword() {
        Product product1 = new Product();
        Product product2 = new Product();
        List<Product> products = Arrays.asList(product1, product2);

        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.searchProduct(null);

        assertEquals(2, result.size());
        verify(productRepository).findAll();
    }

    @Test
    void testGetAllProducts() {
        Product product1 = new Product();
        Product product2 = new Product();
        List<Product> products = Arrays.asList(product1, product2);

        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
        verify(productRepository).findAll();
    }
}
