package com.garage.controller;

import com.garage.dao.InvoiceDAO;
import com.garage.dao.StatisticsDAO;
import com.garage.model.Invoice;
import com.garage.model.PartStat;
import com.garage.model.ServiceStat;
import java.sql.Date;
import java.util.List;

/**
 * Controller for statistics operations
 */
public class StatisticsController {
    private StatisticsDAO statisticsDAO;
    private InvoiceDAO invoiceDAO;
    
    public StatisticsController() {
        this.statisticsDAO = new StatisticsDAO();
        this.invoiceDAO = new InvoiceDAO();
    }
    
    /**
     * Gets service statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of service statistics
     */
    public List<ServiceStat> getServiceStatistics(Date dateStart, Date dateEnd) {
        return statisticsDAO.getServiceStatsByDateRange(dateStart, dateEnd);
    }
    
    /**
     * Gets part statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of part statistics
     */
    public List<PartStat> getPartStatistics(Date dateStart, Date dateEnd) {
        return statisticsDAO.getPartStatsByDateRange(dateStart, dateEnd);
    }
    
    /**
     * Gets invoices containing a specific service
     * @param serviceName Service name
     * @return List of invoices
     */
    public List<Invoice> getInvoicesByService(String serviceName) {
        return invoiceDAO.getInvoicesByService(serviceName);
    }
    
    /**
     * Gets invoices containing a specific part
     * @param partName Part name
     * @return List of invoices
     */
    public List<Invoice> getInvoicesByPart(String partName) {
        return invoiceDAO.getInvoicesByPart(partName);
    }
    
    /**
     * Gets invoice details by ID
     * @param invoiceId Invoice ID
     * @return Invoice object
     */
    public Invoice getInvoiceDetails(String invoiceId) {
        return invoiceDAO.getInvoiceById(invoiceId);
    }
}

