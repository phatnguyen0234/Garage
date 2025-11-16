package com.garage.service;

import com.garage.dao.InvoiceDAO;
import com.garage.model.Invoice;
import java.util.List;

/**
 * InvoiceService class - Handles invoice operations
 * Step 18: InvoiceListView class calls Invoice class
 * Step 19: Invoice class implements SearchInvoice() function
 * Step 24: InvoiceView class calls Invoice class
 * Step 25: Invoice class implements GetInvoice() function
 */
public class InvoiceService {
    private InvoiceDAO invoiceDAO;
    
    public InvoiceService() {
        this.invoiceDAO = new InvoiceDAO();
    }
    
    /**
     * Step 19: SearchInvoice() function
     * Searches invoices by service name
     * @param serviceName Service name
     * @return List of invoices containing the service
     */
    public List<Invoice> SearchInvoice(String serviceName) {
        return invoiceDAO.getInvoicesByService(serviceName);
    }
    
    /**
     * SearchInvoice() function for parts
     * @param partName Part name
     * @return List of invoices containing the part
     */
    public List<Invoice> SearchInvoiceByPart(String partName) {
        return invoiceDAO.getInvoicesByPart(partName);
    }
    
    /**
     * Step 25: GetInvoice() function
     * Gets invoice details by ID
     * @param invoiceId Invoice ID
     * @return Invoice object
     */
    public Invoice GetInvoice(String invoiceId) {
        return invoiceDAO.getInvoiceById(invoiceId);
    }
}

