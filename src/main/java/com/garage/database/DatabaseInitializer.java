package com.garage.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the database schema
 */
public class DatabaseInitializer {
    
    /**
     * Creates the database and all required tables
     */
    public static void initializeDatabase() {
        try {
            // Connect without specifying database
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC", 
                "root", 
                ""
            );
            Statement stmt = conn.createStatement();
            
            // Create database
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS garage_db");
            stmt.executeUpdate("USE garage_db");
            
            // Create tables
            createTables(stmt);
            
            stmt.close();
            conn.close();
            System.out.println("Database initialized successfully!");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createTables(Statement stmt) throws SQLException {
        // Customer table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblCustomer (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "address VARCHAR(255), " +
            "phone VARCHAR(255), " +
            "email VARCHAR(255), " +
            "username VARCHAR(255) UNIQUE, " +
            "password VARCHAR(255)" +
            ")");
        
        // Date table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblDate (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "date_start DATE NOT NULL, " +
            "date_end DATE" +
            ")");
        
        // Date_Booked table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblDate_Booked (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "date DATE NOT NULL, " +
            "tblCustomerid VARCHAR(255), " +
            "tblDateid VARCHAR(255), " +
            "FOREIGN KEY (tblCustomerid) REFERENCES tblCustomer(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (tblDateid) REFERENCES tblDate(id) ON DELETE CASCADE" +
            ")");
        
        // Appointment table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Appointment (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "address VARCHAR(255), " +
            "phone VARCHAR(255), " +
            "email VARCHAR(255), " +
            "service VARCHAR(255), " +
            "part VARCHAR(255), " +
            "tblCustomerid VARCHAR(255), " +
            "tblDateid VARCHAR(255), " +
            "FOREIGN KEY (tblCustomerid) REFERENCES tblCustomer(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (tblDateid) REFERENCES tblDate(id) ON DELETE CASCADE" +
            ")");
        
        // Service table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblService (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "price FLOAT(10,2) NOT NULL" +
            ")");
        
        // Part table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblPart (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "supplier VARCHAR(255), " +
            "price FLOAT(10,2) NOT NULL" +
            ")");
        
        // Invoice table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblInvoice (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name_customer VARCHAR(255), " +
            "name_staff VARCHAR(255), " +
            "date DATE NOT NULL, " +
            "total FLOAT(10,2) NOT NULL, " +
            "payment_method VARCHAR(255), " +
            "status VARCHAR(255)" +
            ")");
        
        // Service_Used table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblService_Used (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "price FLOAT(10,2) NOT NULL, " +
            "quantity INT NOT NULL, " +
            "subtotal FLOAT(10,2) NOT NULL, " +
            "tblServiceid VARCHAR(255), " +
            "tblInvoiceid VARCHAR(255), " +
            "FOREIGN KEY (tblServiceid) REFERENCES tblService(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (tblInvoiceid) REFERENCES tblInvoice(id) ON DELETE CASCADE" +
            ")");
        
        // Part_Used table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblPart_Used (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "price FLOAT(10,2) NOT NULL, " +
            "quantity INT NOT NULL, " +
            "subtotal FLOAT(10,2) NOT NULL, " +
            "tblPartid VARCHAR(255), " +
            "tblInvoiceid VARCHAR(255), " +
            "FOREIGN KEY (tblPartid) REFERENCES tblPart(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (tblInvoiceid) REFERENCES tblInvoice(id) ON DELETE CASCADE" +
            ")");
        
        // Management_Staff table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tblManagement_Staff (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "dob DATE, " +
            "address VARCHAR(255), " +
            "phone VARCHAR(255), " +
            "role VARCHAR(255), " +
            "username VARCHAR(255) UNIQUE, " +
            "password VARCHAR(255)" +
            ")");
        
        // ServiceStat table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS ServiceStat (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "revenue FLOAT(10,2) DEFAULT 0, " +
            "time_used INT DEFAULT 0" +
            ")");
        
        // PartStat table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS PartStat (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "name VARCHAR(255) NOT NULL, " +
            "revenue FLOAT(10,2) DEFAULT 0, " +
            "time_used INT DEFAULT 0" +
            ")");
        
        // ServiceStat_Detail table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS ServiceStat_Detail (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "date_start DATE NOT NULL, " +
            "date_end DATE NOT NULL, " +
            "name VARCHAR(255) NOT NULL, " +
            "revenue FLOAT(10,2) DEFAULT 0, " +
            "time_used INT DEFAULT 0, " +
            "stat_id VARCHAR(255), " +
            "staff_id VARCHAR(255), " +
            "FOREIGN KEY (stat_id) REFERENCES ServiceStat(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (staff_id) REFERENCES tblManagement_Staff(id) ON DELETE CASCADE" +
            ")");
        
        // PartStat_Detail table
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS PartStat_Detail (" +
            "id VARCHAR(255) PRIMARY KEY, " +
            "date_start DATE NOT NULL, " +
            "date_end DATE NOT NULL, " +
            "name VARCHAR(255) NOT NULL, " +
            "revenue FLOAT(10,2) DEFAULT 0, " +
            "time_used INT DEFAULT 0, " +
            "stat_id VARCHAR(255), " +
            "staff_id VARCHAR(255), " +
            "FOREIGN KEY (stat_id) REFERENCES PartStat(id) ON DELETE CASCADE, " +
            "FOREIGN KEY (staff_id) REFERENCES tblManagement_Staff(id) ON DELETE CASCADE" +
            ")");
        
        // Insert sample data
        insertSampleData(stmt);
    }
    
    private static void insertSampleData(Statement stmt) throws SQLException {
        // Insert sample services - matching the image data
        stmt.executeUpdate("INSERT IGNORE INTO tblService VALUES " +
            "('DV01', 'Thay dầu máy', 200000.00), " +
            "('DV02', 'Rửa xe', 100000.00), " +
            "('DV03', 'Kiểm tra phanh', 50000.00), " +
            "('SVC001', 'Oil Change', 50.00), " +
            "('SVC002', 'Brake Repair', 150.00), " +
            "('SVC003', 'Engine Tune-up', 200.00), " +
            "('SVC004', 'Tire Replacement', 100.00), " +
            "('SVC005', 'Car Wash', 30.00), " +
            "('SVC006', 'Battery Replacement', 120.00), " +
            "('SVC007', 'AC Repair', 180.00)");
        
        // Insert sample parts
        stmt.executeUpdate("INSERT IGNORE INTO tblPart VALUES " +
            "('PART001', 'Brake Pad', 'Supplier A', 30.00), " +
            "('PART002', 'Oil Filter', 'Supplier B', 15.00), " +
            "('PART003', 'Spark Plug', 'Supplier A', 25.00), " +
            "('PART004', 'Tire', 'Supplier C', 80.00), " +
            "('PART005', 'Engine Oil', 'Supplier B', 45.00), " +
            "('PART006', 'Air Filter', 'Supplier A', 20.00), " +
            "('PART007', 'Battery', 'Supplier D', 150.00)");
        
        // Insert sample dates
        stmt.executeUpdate("INSERT IGNORE INTO tblDate VALUES " +
            "('DATE001', '2024-01-01', '2024-12-31'), " +
            "('DATE002', '2024-10-01', '2024-10-31'), " +
            "('DATE003', '2024-11-01', '2024-11-30')");
        
        // Insert sample invoices with different dates - matching image data
        stmt.executeUpdate("INSERT IGNORE INTO tblInvoice VALUES " +
            "('HD001', 'Tran A', 'Le Minh', '2024-10-01', 800000.00, 'Cash', 'Paid'), " +
            "('HD002', 'Vu B', 'Le Minh', '2024-10-25', 200000.00, 'Card', 'Paid'), " +
            "('INV001', 'Tran Van A', 'Le Minh', '2024-10-05', 800000.00, 'Cash', 'Paid'), " +
            "('INV002', 'Nguyen Thi B', 'Le Minh', '2024-10-10', 500000.00, 'Card', 'Paid'), " +
            "('INV003', 'Pham Van C', 'Le Minh', '2024-10-15', 1200000.00, 'Cash', 'Paid'), " +
            "('INV004', 'Hoang Thi D', 'Le Minh', '2024-10-20', 300000.00, 'Card', 'Paid'), " +
            "('INV005', 'Vu Van E', 'Le Minh', '2024-10-25', 950000.00, 'Cash', 'Paid'), " +
            "('INV006', 'Tran Thi F', 'Le Minh', '2024-11-02', 650000.00, 'Card', 'Paid'), " +
            "('INV007', 'Nguyen Van G', 'Le Minh', '2024-11-08', 1100000.00, 'Cash', 'Paid'), " +
            "('INV008', 'Le Thi H', 'Le Minh', '2024-11-12', 400000.00, 'Card', 'Paid'), " +
            "('INV009', 'Pham Van I', 'Le Minh', '2024-11-18', 750000.00, 'Cash', 'Paid'), " +
            "('INV010', 'Hoang Van J', 'Le Minh', '2024-11-22', 550000.00, 'Card', 'Paid')");
        
        // Insert Service_Used data matching the image exactly
        // Thay dầu máy (DV01) - Revenue: 1000000, Times: 2 (appears in 2 invoices)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU100', 'Thay dầu máy', 200000.00, 4, 800000.00, 'DV01', 'HD001'), " +
            "('SU101', 'Thay dầu máy', 200000.00, 1, 200000.00, 'DV01', 'HD002')");
        
        // Rửa xe (DV02) - Revenue: 500000, Times: 5 (appears in 5 invoices)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU102', 'Rửa xe', 100000.00, 1, 100000.00, 'DV02', 'HD001'), " +
            "('SU103', 'Rửa xe', 100000.00, 1, 100000.00, 'DV02', 'HD002'), " +
            "('SU104', 'Rửa xe', 100000.00, 1, 100000.00, 'DV02', 'INV001'), " +
            "('SU105', 'Rửa xe', 100000.00, 1, 100000.00, 'DV02', 'INV002'), " +
            "('SU106', 'Rửa xe', 100000.00, 1, 100000.00, 'DV02', 'INV003')");
        
        // Kiểm tra phanh (DV03) - Revenue: 100000, Times: 2 (appears in 2 invoices)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU107', 'Kiểm tra phanh', 50000.00, 1, 50000.00, 'DV03', 'HD001'), " +
            "('SU108', 'Kiểm tra phanh', 50000.00, 1, 50000.00, 'DV03', 'INV003')");
        
        // Insert Service_Used data - Oil Change (additional data)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU001', 'Oil Change', 50.00, 8, 400.00, 'SVC001', 'INV001'), " +
            "('SU002', 'Oil Change', 50.00, 5, 250.00, 'SVC001', 'INV002'), " +
            "('SU003', 'Oil Change', 50.00, 10, 500.00, 'SVC001', 'INV003'), " +
            "('SU004', 'Oil Change', 50.00, 3, 150.00, 'SVC001', 'INV004'), " +
            "('SU005', 'Oil Change', 50.00, 7, 350.00, 'SVC001', 'INV005'), " +
            "('SU006', 'Oil Change', 50.00, 6, 300.00, 'SVC001', 'INV006'), " +
            "('SU007', 'Oil Change', 50.00, 9, 450.00, 'SVC001', 'INV007'), " +
            "('SU008', 'Oil Change', 50.00, 4, 200.00, 'SVC001', 'INV008'), " +
            "('SU009', 'Oil Change', 50.00, 8, 400.00, 'SVC001', 'INV009'), " +
            "('SU010', 'Oil Change', 50.00, 5, 250.00, 'SVC001', 'INV010')");
        
        // Insert Service_Used data - Brake Repair (second highest)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU011', 'Brake Repair', 150.00, 2, 300.00, 'SVC002', 'INV001'), " +
            "('SU012', 'Brake Repair', 150.00, 1, 150.00, 'SVC002', 'INV002'), " +
            "('SU013', 'Brake Repair', 150.00, 3, 450.00, 'SVC002', 'INV003'), " +
            "('SU014', 'Brake Repair', 150.00, 1, 150.00, 'SVC002', 'INV005'), " +
            "('SU015', 'Brake Repair', 150.00, 2, 300.00, 'SVC002', 'INV007'), " +
            "('SU016', 'Brake Repair', 150.00, 1, 150.00, 'SVC002', 'INV009')");
        
        // Insert Service_Used data - Engine Tune-up (third)
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU017', 'Engine Tune-up', 200.00, 2, 400.00, 'SVC003', 'INV003'), " +
            "('SU018', 'Engine Tune-up', 200.00, 1, 200.00, 'SVC003', 'INV005'), " +
            "('SU019', 'Engine Tune-up', 200.00, 2, 400.00, 'SVC003', 'INV007'), " +
            "('SU020', 'Engine Tune-up', 200.00, 1, 200.00, 'SVC003', 'INV009')");
        
        // Insert Service_Used data - Tire Replacement
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU021', 'Tire Replacement', 100.00, 1, 100.00, 'SVC004', 'INV002'), " +
            "('SU022', 'Tire Replacement', 100.00, 2, 200.00, 'SVC004', 'INV006'), " +
            "('SU023', 'Tire Replacement', 100.00, 1, 100.00, 'SVC004', 'INV008')");
        
        // Insert Service_Used data - Car Wash
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU024', 'Car Wash', 30.00, 5, 150.00, 'SVC005', 'INV004'), " +
            "('SU025', 'Car Wash', 30.00, 3, 90.00, 'SVC005', 'INV006'), " +
            "('SU026', 'Car Wash', 30.00, 4, 120.00, 'SVC005', 'INV010')");
        
        // Insert Service_Used data - Battery Replacement
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU027', 'Battery Replacement', 120.00, 1, 120.00, 'SVC006', 'INV001'), " +
            "('SU028', 'Battery Replacement', 120.00, 1, 120.00, 'SVC006', 'INV007')");
        
        // Insert Service_Used data - AC Repair
        stmt.executeUpdate("INSERT IGNORE INTO tblService_Used VALUES " +
            "('SU029', 'AC Repair', 180.00, 1, 180.00, 'SVC007', 'INV003'), " +
            "('SU030', 'AC Repair', 180.00, 1, 180.00, 'SVC007', 'INV005')");
        
        // Insert Part_Used data - Engine Oil (highest revenue)
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU001', 'Engine Oil', 45.00, 10, 450.00, 'PART005', 'INV001'), " +
            "('PU002', 'Engine Oil', 45.00, 8, 360.00, 'PART005', 'INV002'), " +
            "('PU003', 'Engine Oil', 45.00, 12, 540.00, 'PART005', 'INV003'), " +
            "('PU004', 'Engine Oil', 45.00, 6, 270.00, 'PART005', 'INV005'), " +
            "('PU005', 'Engine Oil', 45.00, 9, 405.00, 'PART005', 'INV007'), " +
            "('PU006', 'Engine Oil', 45.00, 7, 315.00, 'PART005', 'INV009')");
        
        // Insert Part_Used data - Tire (second highest)
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU007', 'Tire', 80.00, 4, 320.00, 'PART004', 'INV002'), " +
            "('PU008', 'Tire', 80.00, 2, 160.00, 'PART004', 'INV004'), " +
            "('PU009', 'Tire', 80.00, 3, 240.00, 'PART004', 'INV006'), " +
            "('PU010', 'Tire', 80.00, 5, 400.00, 'PART004', 'INV008'), " +
            "('PU011', 'Tire', 80.00, 3, 240.00, 'PART004', 'INV010')");
        
        // Insert Part_Used data - Battery (third)
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU012', 'Battery', 150.00, 2, 300.00, 'PART007', 'INV001'), " +
            "('PU013', 'Battery', 150.00, 1, 150.00, 'PART007', 'INV003'), " +
            "('PU014', 'Battery', 150.00, 2, 300.00, 'PART007', 'INV007')");
        
        // Insert Part_Used data - Brake Pad
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU015', 'Brake Pad', 30.00, 4, 120.00, 'PART001', 'INV001'), " +
            "('PU016', 'Brake Pad', 30.00, 3, 90.00, 'PART001', 'INV005'), " +
            "('PU017', 'Brake Pad', 30.00, 5, 150.00, 'PART001', 'INV009')");
        
        // Insert Part_Used data - Oil Filter
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU018', 'Oil Filter', 15.00, 8, 120.00, 'PART002', 'INV002'), " +
            "('PU019', 'Oil Filter', 15.00, 6, 90.00, 'PART002', 'INV004'), " +
            "('PU020', 'Oil Filter', 15.00, 10, 150.00, 'PART002', 'INV006')");
        
        // Insert Part_Used data - Spark Plug
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU021', 'Spark Plug', 25.00, 4, 100.00, 'PART003', 'INV003'), " +
            "('PU022', 'Spark Plug', 25.00, 3, 75.00, 'PART003', 'INV007')");
        
        // Insert Part_Used data - Air Filter
        stmt.executeUpdate("INSERT IGNORE INTO tblPart_Used VALUES " +
            "('PU023', 'Air Filter', 20.00, 5, 100.00, 'PART006', 'INV004'), " +
            "('PU024', 'Air Filter', 20.00, 4, 80.00, 'PART006', 'INV008')");
    }
}

