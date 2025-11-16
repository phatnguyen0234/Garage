package com.garage.ui;

import com.garage.controller.AppointmentController;
import com.garage.dao.PartDAO;
import com.garage.dao.ServiceDAO;
import com.garage.model.Part;
import com.garage.model.Service;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 * JavaFX view for customer appointment booking
 */
public class AppointmentBookingView {
    private Stage stage;
    private AppointmentController appointmentController;
    private ServiceDAO serviceDAO;
    private PartDAO partDAO;
    
    public AppointmentBookingView(Stage stage) {
        this.stage = stage;
        this.appointmentController = new AppointmentController();
        this.serviceDAO = new ServiceDAO();
        this.partDAO = new PartDAO();
    }
    
    /**
     * Shows the appointment booking form
     */
    public void show() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Title
        Label titleLabel = new Label("Đặt Lịch Hẹn");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Form fields
        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);
        
        // Customer Information
        Label nameLabel = new Label("Họ và Tên:");
        TextField nameField = new TextField();
        nameField.setPrefWidth(300);
        
        Label addressLabel = new Label("Địa chỉ:");
        TextField addressField = new TextField();
        addressField.setPrefWidth(300);
        
        Label phoneLabel = new Label("Số điện thoại:");
        TextField phoneField = new TextField();
        phoneField.setPrefWidth(300);
        
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPrefWidth(300);
        
        Label usernameLabel = new Label("Tên đăng nhập:");
        TextField usernameField = new TextField();
        usernameField.setPrefWidth(300);
        
        Label passwordLabel = new Label("Mật khẩu:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(300);
        
        // Service and Part Selection
        Label serviceLabel = new Label("Dịch vụ:");
        ComboBox<String> serviceCombo = new ComboBox<>();
        serviceCombo.setPrefWidth(300);
        List<Service> services = serviceDAO.getAllServices();
        for (Service s : services) {
            serviceCombo.getItems().add(s.getName());
        }
        
        Label partLabel = new Label("Phụ tùng:");
        ComboBox<String> partCombo = new ComboBox<>();
        partCombo.setPrefWidth(300);
        List<Part> parts = partDAO.getAllParts();
        for (Part p : parts) {
            partCombo.getItems().add(p.getName());
        }
        
        // Date Selection
        Label dateLabel = new Label("Ngày hẹn:");
        DatePicker datePicker = new DatePicker();
        datePicker.setPrefWidth(300);
        datePicker.setValue(LocalDate.now());
        
        // Add to grid
        formGrid.add(nameLabel, 0, 0);
        formGrid.add(nameField, 1, 0);
        formGrid.add(addressLabel, 0, 1);
        formGrid.add(addressField, 1, 1);
        formGrid.add(phoneLabel, 0, 2);
        formGrid.add(phoneField, 1, 2);
        formGrid.add(emailLabel, 0, 3);
        formGrid.add(emailField, 1, 3);
        formGrid.add(usernameLabel, 0, 4);
        formGrid.add(usernameField, 1, 4);
        formGrid.add(passwordLabel, 0, 5);
        formGrid.add(passwordField, 1, 5);
        formGrid.add(serviceLabel, 0, 6);
        formGrid.add(serviceCombo, 1, 6);
        formGrid.add(partLabel, 0, 7);
        formGrid.add(partCombo, 1, 7);
        formGrid.add(dateLabel, 0, 8);
        formGrid.add(datePicker, 1, 8);
        
        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button bookButton = new Button("Đặt Lịch");
        bookButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
        bookButton.setPrefWidth(150);
        
        Button cancelButton = new Button("Hủy");
        cancelButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
        cancelButton.setPrefWidth(150);
        
        buttonBox.getChildren().addAll(bookButton, cancelButton);
        
        // Status label
        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        
        // Book button action
        bookButton.setOnAction(e -> {
            if (validateForm(nameField, phoneField, emailField, usernameField, 
                            passwordField, serviceCombo, datePicker)) {
                try {
                    Date appointmentDate = Date.valueOf(datePicker.getValue());
                    String service = serviceCombo.getValue() != null ? serviceCombo.getValue() : "";
                    String part = partCombo.getValue() != null ? partCombo.getValue() : "";
                    
                    boolean success = appointmentController.bookAppointment(
                        nameField.getText(),
                        addressField.getText(),
                        phoneField.getText(),
                        emailField.getText(),
                        usernameField.getText(),
                        passwordField.getText(),
                        service,
                        part,
                        appointmentDate
                    );
                    
                    if (success) {
                        statusLabel.setText("Đặt lịch thành công!");
                        statusLabel.setStyle("-fx-text-fill: #27ae60;");
                        // Clear form
                        nameField.clear();
                        addressField.clear();
                        phoneField.clear();
                        emailField.clear();
                        usernameField.clear();
                        passwordField.clear();
                        serviceCombo.getSelectionModel().clearSelection();
                        partCombo.getSelectionModel().clearSelection();
                        datePicker.setValue(LocalDate.now());
                    } else {
                        statusLabel.setText("Lỗi khi đặt lịch. Vui lòng thử lại!");
                        statusLabel.setStyle("-fx-text-fill: #e74c3c;");
                    }
                } catch (Exception ex) {
                    statusLabel.setText("Lỗi: " + ex.getMessage());
                    statusLabel.setStyle("-fx-text-fill: #e74c3c;");
                    ex.printStackTrace();
                }
            } else {
                statusLabel.setText("Vui lòng điền đầy đủ thông tin bắt buộc!");
                statusLabel.setStyle("-fx-text-fill: #e74c3c;");
            }
        });
        
        cancelButton.setOnAction(e -> {
            stage.close();
        });
        
        root.getChildren().addAll(titleLabel, formGrid, buttonBox, statusLabel);
        
        Scene scene = new Scene(root, 600, 700);
        stage.setScene(scene);
        stage.setTitle("Đặt Lịch Hẹn - Garage Management System");
        stage.setResizable(false);
        stage.show();
    }
    
    private boolean validateForm(TextField name, TextField phone, TextField email,
                                TextField username, PasswordField password,
                                ComboBox<String> service, DatePicker date) {
        return !name.getText().trim().isEmpty() &&
               !phone.getText().trim().isEmpty() &&
               !email.getText().trim().isEmpty() &&
               !username.getText().trim().isEmpty() &&
               !password.getText().trim().isEmpty() &&
               date.getValue() != null;
    }
}

