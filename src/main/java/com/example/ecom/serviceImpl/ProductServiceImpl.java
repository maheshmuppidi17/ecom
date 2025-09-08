package com.example.ecom.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.model.Product;
import com.example.ecom.repo.ProductRepository;
import com.example.ecom.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductResponse addProduct(ProductRequest productRequest) {
		if (productRepository.findByName(productRequest.getName()).isPresent()) {
			throw new RuntimeException("Product already exists");
		}
		Product product = new Product();
		BeanUtils.copyProperties(productRequest, product);

		Product savedProduct = productRepository.save(product);
		ProductResponse productResponse = new ProductResponse();
		BeanUtils.copyProperties(savedProduct, productResponse);

		return productResponse;
	}

	public List<Product> searchProduct(String keyword) {
		if (keyword == null || keyword.isBlank()) {
			return productRepository.findAll();
		}

		List<Product> products = productRepository.findByNameContainingIgnoreCase(keyword);
		if (products == null || products.isEmpty()) {
			throw new NoSuchElementException("The searched product '" + keyword + "' is not available.");
		}

		return products;
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
}
