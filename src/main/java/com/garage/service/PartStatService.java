package com.garage.service;

import com.garage.dao.StatisticsDAO;
import com.garage.model.PartStat;
import java.sql.Date;
import java.util.List;

/**
 * PartStatService class - Handles part statistics operations
 * Step 12: StatisticView class calls ServiceStat/PartStat class
 * Step 13: ServiceStat/PartStat class implements GetStat() function
 */
public class PartStatService {
    private StatisticsDAO statisticsDAO;
    
    public PartStatService() {
        this.statisticsDAO = new StatisticsDAO();
    }
    
    /**
     * Step 13: GetStat() function
     * Gets part statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of PartStat objects
     */
    public List<PartStat> GetStat(Date dateStart, Date dateEnd) {
        return statisticsDAO.getPartStatsByDateRange(dateStart, dateEnd);
    }
}

