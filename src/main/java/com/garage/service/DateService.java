package com.garage.service;

import com.garage.dao.DateDAO;
import com.garage.model.DateEntity;
import java.sql.Date;
import java.util.List;

/**
 * DateService class - Handles date operations
 * Step 4: Date class implements GetDateList() function
 */
public class DateService {
    private DateDAO dateDAO;
    
    public DateService() {
        this.dateDAO = new DateDAO();
    }
    
    /**
     * Step 4: GetDateList() function
     * Gets list of available dates
     * @return List of DateEntity objects
     */
    public List<DateEntity> GetDateList() {
        return dateDAO.getAllDates();
    }
    
    /**
     * Creates a new date entry
     * @param dateStart Start date
     * @param dateEnd End date
     * @return DateEntity object
     */
    public DateEntity createDate(Date dateStart, Date dateEnd) {
        DateEntity dateEntity = new DateEntity();
        dateEntity.setDateStart(dateStart);
        dateEntity.setDateEnd(dateEnd);
        if (dateDAO.createDate(dateEntity)) {
            List<DateEntity> dates = dateDAO.getAllDates();
            return dates.stream()
                .filter(d -> d.getDateStart().equals(dateStart))
                .findFirst()
                .orElse(null);
        }
        return null;
    }
}

