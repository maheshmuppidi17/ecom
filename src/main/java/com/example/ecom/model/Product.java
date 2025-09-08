package com.example.ecom.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products") 
public class Product {

    @Id
    private String id; 
    private String name;
    private String description;
    private Double price;
    private Integer quantity;
    private String size;
    private boolean availability;
	private Double carbonFootPrint;

    public Product() {}

	public Product(String id, String name, String description, Double price, Integer quantity, String size,
			boolean availability, Double carbonFootPrint) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.quantity = quantity;
		this.size = size;
		this.availability = availability;
		this.carbonFootPrint = carbonFootPrint;
	}

	public String getId() { return id; }
    public void setId(String id) { this.id = id; }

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
