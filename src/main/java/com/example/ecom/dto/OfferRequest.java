package com.example.ecom.dto;

import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OfferRequest {

	@NotBlank(message = "Offer code is required")
	@Indexed(unique = true)
	private String code;

	@Min(value = 1, message = "Discount must be at least 1%")
	@Max(value = 90, message = "Discount cannot exceed 90%")
	private int discountPercentage;
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(int discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
}
