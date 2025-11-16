package com.garage.model;

/**
 * Part entity class
 */
public class Part {
    private String id;
    private String name;
    private String supplier;
    private double price;
    
    public Part() {
    }
    
    public Part(String id, String name, String supplier, double price) {
        this.id = id;
        this.name = name;
        this.supplier = supplier;
        this.price = price;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getSupplier() {
        return supplier;
    }
    
    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
}

