package com.garage.service;

import com.garage.dao.StatisticsDAO;
import com.garage.model.ServiceStat;
import java.sql.Date;
import java.util.List;

/**
 * ServiceStatService class - Handles service statistics operations
 * Step 12: StatisticView class calls ServiceStat/PartStat class
 * Step 13: ServiceStat/PartStat class implements GetStat() function
 */
public class ServiceStatService {
    private StatisticsDAO statisticsDAO;
    
    public ServiceStatService() {
        this.statisticsDAO = new StatisticsDAO();
    }
    
    /**
     * Step 13: GetStat() function
     * Gets service statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of ServiceStat objects
     */
    public List<ServiceStat> GetStat(Date dateStart, Date dateEnd) {
        return statisticsDAO.getServiceStatsByDateRange(dateStart, dateEnd);
    }
}

