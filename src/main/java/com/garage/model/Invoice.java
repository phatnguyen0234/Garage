package com.garage.model;

import java.sql.Date;

/**
 * Invoice entity class
 */
public class Invoice {
    private String id;
    private String nameCustomer;
    private String nameStaff;
    private Date date;
    private double total;
    private String paymentMethod;
    private String status;
    
    public Invoice() {
    }
    
    public Invoice(String id, String nameCustomer, String nameStaff, 
                  Date date, double total, String paymentMethod, String status) {
        this.id = id;
        this.nameCustomer = nameCustomer;
        this.nameStaff = nameStaff;
        this.date = date;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNameCustomer() {
        return nameCustomer;
    }
    
    public void setNameCustomer(String nameCustomer) {
        this.nameCustomer = nameCustomer;
    }
    
    public String getNameStaff() {
        return nameStaff;
    }
    
    public void setNameStaff(String nameStaff) {
        this.nameStaff = nameStaff;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}

