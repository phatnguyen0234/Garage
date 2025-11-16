package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.Service;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Service
 */
public class ServiceDAO {
    
    /**
     * Gets all services
     * @return List of all services
     */
    public List<Service> getAllServices() {
        List<Service> services = new ArrayList<>();
        String sql = "SELECT * FROM tblService";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Service service = new Service();
                service.setId(rs.getString("id"));
                service.setName(rs.getString("name"));
                service.setPrice(rs.getDouble("price"));
                services.add(service);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all services: " + e.getMessage());
        }
        return services;
    }
    
    /**
     * Gets a service by name
     * @param name Service name
     * @return Service object if found, null otherwise
     */
    public Service getServiceByName(String name) {
        String sql = "SELECT * FROM tblService WHERE name = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Service service = new Service();
                service.setId(rs.getString("id"));
                service.setName(rs.getString("name"));
                service.setPrice(rs.getDouble("price"));
                return service;
            }
        } catch (SQLException e) {
            System.err.println("Error getting service by name: " + e.getMessage());
        }
        return null;
    }
}

