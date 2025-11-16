package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.DateEntity;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Data Access Object for Date
 */
public class DateDAO {
    
    /**
     * Creates a new date entry
     * @param dateEntity DateEntity object to insert
     * @return true if successful, false otherwise
     */
    public boolean createDate(DateEntity dateEntity) {
        String sql = "INSERT INTO tblDate (id, date_start, date_end) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            if (dateEntity.getId() == null || dateEntity.getId().isEmpty()) {
                dateEntity.setId("DATE" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            }
            
            pstmt.setString(1, dateEntity.getId());
            pstmt.setDate(2, dateEntity.getDateStart());
            pstmt.setDate(3, dateEntity.getDateEnd());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error creating date: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Gets all dates
     * @return List of all dates
     */
    public List<DateEntity> getAllDates() {
        List<DateEntity> dates = new ArrayList<>();
        String sql = "SELECT * FROM tblDate";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                DateEntity date = new DateEntity();
                date.setId(rs.getString("id"));
                date.setDateStart(rs.getDate("date_start"));
                date.setDateEnd(rs.getDate("date_end"));
                dates.add(date);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all dates: " + e.getMessage());
        }
        return dates;
    }
}

