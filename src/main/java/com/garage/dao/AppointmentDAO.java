package com.garage.dao;

import com.garage.database.DatabaseConnection;
import com.garage.model.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Data Access Object for Appointment
 */
public class AppointmentDAO {
    
    /**
     * Creates a new appointment in the database
     * @param appointment Appointment object to insert
     * @return true if successful, false otherwise
     */
    public boolean createAppointment(Appointment appointment) {
        String sql = "INSERT INTO Appointment (id, name, address, phone, email, service, part, tblCustomerid, tblDateid) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            if (appointment.getId() == null || appointment.getId().isEmpty()) {
                appointment.setId("APT" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            }
            
            pstmt.setString(1, appointment.getId());
            pstmt.setString(2, appointment.getName());
            pstmt.setString(3, appointment.getAddress());
            pstmt.setString(4, appointment.getPhone());
            pstmt.setString(5, appointment.getEmail());
            pstmt.setString(6, appointment.getService());
            pstmt.setString(7, appointment.getPart());
            pstmt.setString(8, appointment.getCustomerId());
            pstmt.setString(9, appointment.getDateId());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error creating appointment: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Gets all appointments
     * @return List of all appointments
     */
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM Appointment";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                appointments.add(mapResultSetToAppointment(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all appointments: " + e.getMessage());
        }
        return appointments;
    }
    
    private Appointment mapResultSetToAppointment(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getString("id"));
        appointment.setName(rs.getString("name"));
        appointment.setAddress(rs.getString("address"));
        appointment.setPhone(rs.getString("phone"));
        appointment.setEmail(rs.getString("email"));
        appointment.setService(rs.getString("service"));
        appointment.setPart(rs.getString("part"));
        appointment.setCustomerId(rs.getString("tblCustomerid"));
        appointment.setDateId(rs.getString("tblDateid"));
        return appointment;
    }
}

