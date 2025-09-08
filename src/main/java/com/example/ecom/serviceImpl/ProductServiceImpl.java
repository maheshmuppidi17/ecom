package com.example.ecom.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.exception.ProductAlreadyExistsException;
import com.example.ecom.model.Product;
import com.example.ecom.repo.ProductRepository;
import com.example.ecom.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private static final Logger logger =
    		LoggerFactory.getLogger(ProductServiceImpl.class);
	
    @Autowired
    private ProductRepository productRepository;

    public ProductResponse addProduct(ProductRequest productRequest) {
    	logger.info("product information cannot be null");
		if (productRepository.findByName(productRequest.getName()).isPresent()) {
			throw new ProductAlreadyExistsException("Product already exists");
		}
		Product product = new Product();
		BeanUtils.copyProperties(productRequest, product);

		Product savedProduct = productRepository.save(product);
		ProductResponse productResponse = new ProductResponse();
		BeanUtils.copyProperties(savedProduct, productResponse);

		return productResponse;
	}

	public List<Product> searchProduct(String keyword) {
		logger.info("search product with keyword: "+ keyword);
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
