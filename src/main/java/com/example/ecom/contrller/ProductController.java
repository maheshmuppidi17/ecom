package com.example.ecom.contrller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ecom.dto.AppResponseDto;
import com.example.ecom.dto.ProductRequest;
import com.example.ecom.dto.ProductResponse;
import com.example.ecom.model.Product;
import com.example.ecom.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired private ProductService productService;

    @PostMapping("/register")
	public ResponseEntity<AppResponseDto> addProduct(@Valid @RequestBody ProductRequest productRequest) {
		ProductResponse productResponse = productService.addProduct(productRequest);
		AppResponseDto appResponseDto = new AppResponseDto(1001, "product added successfully", productResponse);
		return new ResponseEntity<AppResponseDto>(appResponseDto, HttpStatus.CREATED);
	}

	@GetMapping("/search")
	public ResponseEntity<AppResponseDto> searchProduct(@RequestParam(required = false) String searchProduct) {
		List<Product> products = productService.searchProduct(searchProduct);
		AppResponseDto appResponseDto = new AppResponseDto(1001, "product searched perfectly", products);
		return new ResponseEntity<AppResponseDto>(appResponseDto, HttpStatus.OK);
	}

	@GetMapping("/getAllProducts")
	public ResponseEntity<List<Product>> getAllProducts() {
		return ResponseEntity.ok(productService.getAllProducts());
	}

}