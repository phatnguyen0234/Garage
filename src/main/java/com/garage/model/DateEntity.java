package com.garage.model;

import java.sql.Date;

/**
 * Date entity class
 */
public class DateEntity {
    private String id;
    private Date dateStart;
    private Date dateEnd;
    
    public DateEntity() {
    }
    
    public DateEntity(String id, Date dateStart, Date dateEnd) {
        this.id = id;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public Date getDateStart() {
        return dateStart;
    }
    
    public void setDateStart(Date dateStart) {
        this.dateStart = dateStart;
    }
    
    public Date getDateEnd() {
        return dateEnd;
    }
    
    public void setDateEnd(Date dateEnd) {
        this.dateEnd = dateEnd;
    }
}

