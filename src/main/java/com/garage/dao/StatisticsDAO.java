package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.PartStat;
import com.garage.model.ServiceStat;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Statistics
 */
public class StatisticsDAO {
    
    /**
     * Gets service statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of service statistics
     */
    public List<ServiceStat> getServiceStatsByDateRange(Date dateStart, Date dateEnd) {
        List<ServiceStat> stats = new ArrayList<>();
        String sql = "SELECT s.name, " +
                     "COALESCE(SUM(su.subtotal), 0) as revenue, " +
                     "COUNT(DISTINCT su.tblInvoiceid) as time_used " +
                     "FROM tblService s " +
                     "INNER JOIN tblService_Used su ON s.id = su.tblServiceid " +
                     "INNER JOIN tblInvoice i ON su.tblInvoiceid = i.id " +
                     "WHERE i.date >= ? AND i.date <= ? " +
                     "GROUP BY s.id, s.name " +
                     "HAVING revenue > 0 " +
                     "ORDER BY revenue DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, dateStart);
            pstmt.setDate(2, dateEnd);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                ServiceStat stat = new ServiceStat();
                stat.setId("SVCSTAT" + rs.getRow());
                stat.setName(rs.getString("name"));
                stat.setRevenue(rs.getDouble("revenue"));
                stat.setTimeUsed(rs.getInt("time_used"));
                stats.add(stat);
            }
        } catch (SQLException e) {
            System.err.println("Error getting service stats: " + e.getMessage());
            e.printStackTrace();
        }
        return stats;
    }
    
    /**
     * Gets part statistics by date range
     * @param dateStart Start date
     * @param dateEnd End date
     * @return List of part statistics
     */
    public List<PartStat> getPartStatsByDateRange(Date dateStart, Date dateEnd) {
        List<PartStat> stats = new ArrayList<>();
        String sql = "SELECT p.name, " +
                     "COALESCE(SUM(pu.subtotal), 0) as revenue, " +
                     "COUNT(DISTINCT pu.tblInvoiceid) as time_used " +
                     "FROM tblPart p " +
                     "INNER JOIN tblPart_Used pu ON p.id = pu.tblPartid " +
                     "INNER JOIN tblInvoice i ON pu.tblInvoiceid = i.id " +
                     "WHERE i.date >= ? AND i.date <= ? " +
                     "GROUP BY p.id, p.name " +
                     "HAVING revenue > 0 " +
                     "ORDER BY revenue DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, dateStart);
            pstmt.setDate(2, dateEnd);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                PartStat stat = new PartStat();
                stat.setId("PARTSTAT" + rs.getRow());
                stat.setName(rs.getString("name"));
                stat.setRevenue(rs.getDouble("revenue"));
                stat.setTimeUsed(rs.getInt("time_used"));
                stats.add(stat);
            }
        } catch (SQLException e) {
            System.err.println("Error getting part stats: " + e.getMessage());
            e.printStackTrace();
        }
        return stats;
    }
}

