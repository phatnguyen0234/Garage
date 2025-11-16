package com.garage.service;

import com.garage.dao.AppointmentDAO;
import com.garage.dao.CustomerDAO;
import com.garage.dao.DateDAO;
import com.garage.model.Appointment;
import com.garage.model.Customer;
import com.garage.model.DateEntity;
import java.sql.Date;
import java.util.UUID;

/**
 * AppointmentService class - Handles appointment operations
 * Step 12: Appointment class implements SaveData() function
 */
public class AppointmentService {
    private AppointmentDAO appointmentDAO;
    private CustomerDAO customerDAO;
    private DateDAO dateDAO;
    
    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
        this.customerDAO = new CustomerDAO();
        this.dateDAO = new DateDAO();
    }
    
    /**
     * Step 12: SaveData() function
     * Saves appointment data to database
     * @param name Customer name
     * @param address Customer address
     * @param phone Customer phone
     * @param email Customer email
     * @param username Customer username
     * @param password Customer password
     * @param service Service requested
     * @param part Part requested
     * @param appointmentDate Appointment date
     * @return true if successful, false otherwise
     */
    public boolean SaveData(String name, String address, String phone,
                           String email, String username, String password,
                           String service, String part, Date appointmentDate) {
        try {
            // Check if customer exists, if not create one
            Customer customer = customerDAO.findByUsername(username);
            if (customer == null) {
                customer = new Customer();
                customer.setName(name);
                customer.setAddress(address);
                customer.setPhone(phone);
                customer.setEmail(email);
                customer.setUsername(username);
                customer.setPassword(password);
                if (!customerDAO.createCustomer(customer)) {
                    return false;
                }
                customer = customerDAO.findByUsername(username);
            }
            
            // Create date entry
            DateEntity dateEntity = new DateEntity();
            dateEntity.setDateStart(appointmentDate);
            dateEntity.setDateEnd(appointmentDate);
            if (!dateDAO.createDate(dateEntity)) {
                return false;
            }
            DateEntity createdDate = dateDAO.getAllDates().stream()
                .filter(d -> d.getDateStart().equals(appointmentDate))
                .findFirst()
                .orElse(null);
            
            if (createdDate == null) {
                return false;
            }
            
            // Create appointment
            Appointment appointment = new Appointment();
            appointment.setId("APT" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            appointment.setName(name);
            appointment.setAddress(address);
            appointment.setPhone(phone);
            appointment.setEmail(email);
            appointment.setService(service);
            appointment.setPart(part);
            appointment.setDate(appointmentDate);
            appointment.setCustomerId(customer.getId());
            appointment.setDateId(createdDate.getId());
            
            return appointmentDAO.createAppointment(appointment);
        } catch (Exception e) {
            System.err.println("Error saving appointment: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

