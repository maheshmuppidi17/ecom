package com.example.ecom.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ProductRequest {

	@NotBlank(message = "Product name is required")
    @Size(max = 100, message = "Product name must be less than 100 characters")
    private String name;

	@NotBlank(message = "Product description is required")
    @Size(max = 500, message = "Description must be less than 500 characters")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "1", inclusive = false, message = "Price must be greater than 0")
    private Double price;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;

	@Pattern(regexp = "^(S|M|L|XL|XXL)$", message = "Size must be one of: S, M, L, XL, XXL")
	private String size;

    private boolean availability;

    @NotNull(message = "Carbon footprint is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Carbon footprint must be non-negative")
    private Double carbonFootPrint;

    public ProductRequest() {}

	public ProductRequest(
			@NotBlank(message = "Product name is required") @Size(max = 100, message = "Product name must be less than 100 characters") String name,
			@NotBlank(message = "Product description is required") @Size(max = 500, message = "Description must be less than 500 characters") String description,
			@NotNull(message = "Price is required") @DecimalMin(value = "1", inclusive = false, message = "Price must be greater than 0") Double price,
			@NotNull(message = "Quantity is required") @Min(value = 1, message = "Quantity must be greater than 0") Integer quantity,
			@Pattern(regexp = "^(S|M|L|XL|XXL)$", message = "Size must be one of: S, M, L, XL, XXL") String size,
			boolean availability,
			@NotNull(message = "Carbon footprint is required") @DecimalMin(value = "0.0", inclusive = true, message = "Carbon footprint must be non-negative") Double carbonFootPrint) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.quantity = quantity;
		this.size = size;
		this.availability = availability;
		this.carbonFootPrint = carbonFootPrint;
	}

	public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

	public String getSize() { return size; }
	public void setSize(String size) { this.size = size; }

	public boolean isAvailability() { return availability; }
	public void setAvailability(boolean availability) { this.availability = availability; }

	public Double getCarbonFootPrint() { return carbonFootPrint; }
	public void setCarbonFootPrint(Double carbonFootPrint) { this.carbonFootPrint = carbonFootPrint; }
}

