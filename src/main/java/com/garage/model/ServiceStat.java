package com.garage.model;

/**
 * ServiceStat entity class for statistics
 */
public class ServiceStat {
    private String id;
    private String name;
    private double revenue;
    private int timeUsed;
    
    public ServiceStat() {
    }
    
    public ServiceStat(String id, String name, double revenue, int timeUsed) {
        this.id = id;
        this.name = name;
        this.revenue = revenue;
        this.timeUsed = timeUsed;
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
    
    public double getRevenue() {
        return revenue;
    }
    
    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
    
    public int getTimeUsed() {
        return timeUsed;
    }
    
    public void setTimeUsed(int timeUsed) {
        this.timeUsed = timeUsed;
    }
}

