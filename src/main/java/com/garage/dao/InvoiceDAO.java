package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.Invoice;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Invoice
 */
public class InvoiceDAO {
    
    /**
     * Gets all invoices
     * @return List of all invoices
     */
    public List<Invoice> getAllInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT * FROM tblInvoice";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                invoices.add(mapResultSetToInvoice(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all invoices: " + e.getMessage());
        }
        return invoices;
    }
    
    /**
     * Gets invoices by service name
     * @param serviceName Service name to filter by
     * @return List of invoices containing the service
     */
    public List<Invoice> getInvoicesByService(String serviceName) {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT DISTINCT i.* FROM tblInvoice i " +
                     "INNER JOIN tblService_Used su ON i.id = su.tblInvoiceid " +
                     "WHERE su.name = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, serviceName);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                invoices.add(mapResultSetToInvoice(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting invoices by service: " + e.getMessage());
        }
        return invoices;
    }
    
    /**
     * Gets invoices by part name
     * @param partName Part name to filter by
     * @return List of invoices containing the part
     */
    public List<Invoice> getInvoicesByPart(String partName) {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT DISTINCT i.* FROM tblInvoice i " +
                     "INNER JOIN tblPart_Used pu ON i.id = pu.tblInvoiceid " +
                     "WHERE pu.name = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, partName);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                invoices.add(mapResultSetToInvoice(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting invoices by part: " + e.getMessage());
        }
        return invoices;
    }
    
    /**
     * Gets invoice details by ID
     * @param invoiceId Invoice ID
     * @return Invoice object if found, null otherwise
     */
    public Invoice getInvoiceById(String invoiceId) {
        String sql = "SELECT * FROM tblInvoice WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, invoiceId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToInvoice(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting invoice by ID: " + e.getMessage());
        }
        return null;
    }
    
    private Invoice mapResultSetToInvoice(ResultSet rs) throws SQLException {
        Invoice invoice = new Invoice();
        invoice.setId(rs.getString("id"));
        invoice.setNameCustomer(rs.getString("name_customer"));
        invoice.setNameStaff(rs.getString("name_staff"));
        invoice.setDate(rs.getDate("date"));
        invoice.setTotal(rs.getDouble("total"));
        invoice.setPaymentMethod(rs.getString("payment_method"));
        invoice.setStatus(rs.getString("status"));
        return invoice;
    }
}

