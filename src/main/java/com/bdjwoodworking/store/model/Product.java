package com.bdjwoodworking.store.model;
import jakarta.peristence.*;

/**
 * Store front web application for BDJWoodworking
 * Author: Lori Ortega
 * Date: 12/17/2026
 * /

/**
 * JPA entity representing a hand crafted woodworking piece in the catalog. 
 */
@Entity
public class Product {
	
	// FIXME: Ensure and Verify connections are made to appropriate classes!!
	
	@ID
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
    private String woodType;
    private String dimensions;
    
    @Column(length = 1000)
    private String description;
    
    // Stored as integer cents (e.g., 9500 = $95.00) to avoid floating-point rounding errors
    private Long priceCents;
    
    // Tracks available inventory; 0 or null indicates out-of-stock or sold one-of-one
    private Integer stockQuantity;
    
    //FIXME: Update to cloudinary secure_url in Sprint 2
    private String imageUrl;
    
    // Default constructor
    public Product() {}
    
    public Product(String name, String woodType, String dimensions, String description,
    		Long priceCents, Integer stockQuantity, String imageUrl) {
    	this.name = name;
    	this.woodType = woodType;
    	this.dimensions = dimensions;
    	this.description = description;
    	this.priceCents = priceCents;
    	this.stockQuantity = stockQuantity;
    	this.imageUrl = imageUrl;
    }
    
    /**
     * Converts stored integer cents into readable USD price string.
     */
    public String getFormattedPrice() {
    	return String.format("$%.2f", priceCents / 100.0);
    }
    
    /**
     * Returns true if the item has no remaining inventory. 
     */
    public boolean isSold() {
    	return stockQuantity == null || stockQuantity <= 0;
    }
    
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getWoodType() { return woodType; }
    public String getDimensions() { return dimensions; }
    public String getDescription() { return description; }
    public Long getPriceCents() { return priceCents; }
    public Integer getStockQuantity() { return stockQuantity; }
    public String getImageUrl() { return imageUrl; }

}
