package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.Part;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Part
 */
public class PartDAO {
    
    /**
     * Gets all parts
     * @return List of all parts
     */
    public List<Part> getAllParts() {
        List<Part> parts = new ArrayList<>();
        String sql = "SELECT * FROM tblPart";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Part part = new Part();
                part.setId(rs.getString("id"));
                part.setName(rs.getString("name"));
                part.setSupplier(rs.getString("supplier"));
                part.setPrice(rs.getDouble("price"));
                parts.add(part);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all parts: " + e.getMessage());
        }
        return parts;
    }
}

