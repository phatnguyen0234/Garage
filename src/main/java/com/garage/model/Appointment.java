package com.garage.model;

import java.sql.Date;

/**
 * Appointment entity class
 */
public class Appointment {
    private String id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String service;
    private String part;
    private Date date;
    private String customerId;
    private String dateId;
    
    public Appointment() {
    }
    
    public Appointment(String id, String name, String address, String phone, 
                     String email, String service, String part, Date date,
                     String customerId, String dateId) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.service = service;
        this.part = part;
        this.date = date;
        this.customerId = customerId;
        this.dateId = dateId;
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
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getService() {
        return service;
    }
    
    public void setService(String service) {
        this.service = service;
    }
    
    public String getPart() {
        return part;
    }
    
    public void setPart(String part) {
        this.part = part;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getDateId() {
        return dateId;
    }
    
    public void setDateId(String dateId) {
        this.dateId = dateId;
    }
}

