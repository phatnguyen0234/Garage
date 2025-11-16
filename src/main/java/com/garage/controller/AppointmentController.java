package com.garage.controller;

import com.garage.dao.AppointmentDAO;
import com.garage.dao.CustomerDAO;
import com.garage.dao.DateDAO;
import com.garage.model.Appointment;
import com.garage.model.Customer;
import com.garage.model.DateEntity;
import java.sql.Date;

/**
 * Controller for appointment booking operations
 */
public class AppointmentController {
    private AppointmentDAO appointmentDAO;
    private CustomerDAO customerDAO;
    private DateDAO dateDAO;
    
    public AppointmentController() {
        this.appointmentDAO = new AppointmentDAO();
        this.customerDAO = new CustomerDAO();
        this.dateDAO = new DateDAO();
    }
    
    /**
     * Books an appointment for a customer
     * Creates customer if not exists, creates date entry, and creates appointment
     * @param customerName Customer name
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
    public boolean bookAppointment(String customerName, String address, String phone,
                                   String email, String username, String password,
                                   String service, String part, Date appointmentDate) {
        try {
            // Check if customer exists, if not create one
            Customer customer = customerDAO.findByUsername(username);
            if (customer == null) {
                customer = new Customer();
                customer.setName(customerName);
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
            appointment.setName(customerName);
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
            System.err.println("Error booking appointment: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

