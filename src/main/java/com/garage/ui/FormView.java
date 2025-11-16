package com.garage.ui;

import com.garage.dao.PartDAO;
import com.garage.dao.ServiceDAO;
import com.garage.model.Part;
import com.garage.model.Service;
import com.garage.service.AppointmentService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

/**
 * FormView class - Registration Form
 * Step 8: DateView class calls FormView class
 * Step 9: FormView class displays to Customer
 * Step 11: FormView class calls Appointment class
 */
public class FormView {
    private Stage stage;
    private LocalDate selectedDate;
    private AppointmentService appointmentService;
    private ServiceDAO serviceDAO;
    private PartDAO partDAO;
    
    // Validation patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^[0-9]{10,11}$"
    );
    
    public FormView(Stage stage, LocalDate selectedDate) {
        this.stage = stage;
        this.selectedDate = selectedDate;
        this.appointmentService = new AppointmentService();
        this.serviceDAO = new ServiceDAO();
        this.partDAO = new PartDAO();
    }
    
    /**
     * Step 9: FormView class displays to Customer - Registration Form
     */
    public void display() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label("Registration Form");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);
        
        // Customer Information - according to flowchart
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        nameField.setPrefWidth(300);
        nameField.setPromptText("Enter your name");
        Label nameError = new Label();
        nameError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 11px;");
        nameError.setVisible(false);
        
        Label phoneLabel = new Label("Phone:");
        TextField phoneField = new TextField();
        phoneField.setPrefWidth(300);
        phoneField.setPromptText("0123456789");
        Label phoneError = new Label();
        phoneError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 11px;");
        phoneError.setVisible(false);
        
        Label addressLabel = new Label("Address:");
        TextField addressField = new TextField();
        addressField.setPrefWidth(300);
        addressField.setPromptText("Ha Noi");
        Label addressError = new Label();
        addressError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 11px;");
        addressError.setVisible(false);
        
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPrefWidth(300);
        emailField.setPromptText("A@gmail.com");
        Label emailError = new Label();
        emailError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 11px;");
        emailError.setVisible(false);
        
        // Service and Part Selection
        Label serviceLabel = new Label("Service:");
        ComboBox<String> serviceCombo = new ComboBox<>();
        serviceCombo.setPrefWidth(300);
        serviceCombo.setPromptText("Select service (optional)");
        List<Service> services = serviceDAO.getAllServices();
        for (Service s : services) {
            serviceCombo.getItems().add(s.getName());
        }
        
        Label partLabel = new Label("Part:");
        ComboBox<String> partCombo = new ComboBox<>();
        partCombo.setPrefWidth(300);
        partCombo.setPromptText("Select part (optional)");
        List<Part> parts = partDAO.getAllParts();
        for (Part p : parts) {
            partCombo.getItems().add(p.getName());
        }
        
        // Add fields to grid
        formGrid.add(nameLabel, 0, 0);
        formGrid.add(nameField, 1, 0);
        formGrid.add(nameError, 1, 1);
        
        formGrid.add(phoneLabel, 0, 2);
        formGrid.add(phoneField, 1, 2);
        formGrid.add(phoneError, 1, 3);
        
        formGrid.add(addressLabel, 0, 4);
        formGrid.add(addressField, 1, 4);
        formGrid.add(addressError, 1, 5);
        
        formGrid.add(emailLabel, 0, 6);
        formGrid.add(emailField, 1, 6);
        formGrid.add(emailError, 1, 7);
        
        formGrid.add(serviceLabel, 0, 8);
        formGrid.add(serviceCombo, 1, 8);
        
        formGrid.add(partLabel, 0, 9);
        formGrid.add(partCombo, 1, 9);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button confirmButton = new Button("Confirm");
        confirmButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
        confirmButton.setPrefWidth(150);
        
        Button cancelButton = new Button("Cancel");
        cancelButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
        cancelButton.setPrefWidth(150);
        
        buttonBox.getChildren().addAll(confirmButton, cancelButton);
        
        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        
        // Real-time validation
        nameField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                nameError.setText("Name is required");
                nameError.setVisible(true);
            } else {
                nameError.setVisible(false);
            }
        });
        
        phoneField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                phoneError.setText("Phone is required");
                phoneError.setVisible(true);
            } else if (!PHONE_PATTERN.matcher(newVal.trim()).matches()) {
                phoneError.setText("Phone must be 10-11 digits");
                phoneError.setVisible(true);
            } else {
                phoneError.setVisible(false);
            }
        });
        
        addressField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                addressError.setText("Address is required");
                addressError.setVisible(true);
            } else {
                addressError.setVisible(false);
            }
        });
        
        emailField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                emailError.setText("Email is required");
                emailError.setVisible(true);
            } else if (!EMAIL_PATTERN.matcher(newVal.trim()).matches()) {
                emailError.setText("Invalid email format");
                emailError.setVisible(true);
            } else {
                emailError.setVisible(false);
            }
        });
        
        // Step 10: Customer fills personal information on FormView interface and click confirm
        // Step 11: FormView class calls Appointment class
        // Step 12: Appointment class implements SaveData() function
        // Step 13: Appointment class returns result to FormView class
        // Step 14: FormView class calls ConfirmView class
        confirmButton.setOnAction(e -> {
            // Validate all fields
            boolean isValid = true;
            
            if (nameField.getText().trim().isEmpty()) {
                nameError.setText("Name is required");
                nameError.setVisible(true);
                isValid = false;
            } else {
                nameError.setVisible(false);
            }
            
            if (phoneField.getText().trim().isEmpty()) {
                phoneError.setText("Phone is required");
                phoneError.setVisible(true);
                isValid = false;
            } else if (!PHONE_PATTERN.matcher(phoneField.getText().trim()).matches()) {
                phoneError.setText("Phone must be 10-11 digits");
                phoneError.setVisible(true);
                isValid = false;
            } else {
                phoneError.setVisible(false);
            }
            
            if (addressField.getText().trim().isEmpty()) {
                addressError.setText("Address is required");
                addressError.setVisible(true);
                isValid = false;
            } else {
                addressError.setVisible(false);
            }
            
            if (emailField.getText().trim().isEmpty()) {
                emailError.setText("Email is required");
                emailError.setVisible(true);
                isValid = false;
            } else if (!EMAIL_PATTERN.matcher(emailField.getText().trim()).matches()) {
                emailError.setText("Invalid email format");
                emailError.setVisible(true);
                isValid = false;
            } else {
                emailError.setVisible(false);
            }
            
            if (isValid) {
                try {
                    Date appointmentDate = Date.valueOf(selectedDate);
                    String service = serviceCombo.getValue() != null ? serviceCombo.getValue() : "";
                    String part = partCombo.getValue() != null ? partCombo.getValue() : "";
                    
                    // Generate username from email (before @)
                    String username = emailField.getText().trim().split("@")[0];
                    String password = "default123"; // Default password
                    
                    boolean success = appointmentService.SaveData(
                        nameField.getText().trim(),
                        addressField.getText().trim(),
                        phoneField.getText().trim(),
                        emailField.getText().trim(),
                        username,
                        password,
                        service,
                        part,
                        appointmentDate
                    );
                    
                    if (success) {
                        // Step 14: FormView calls ConfirmView
                        ConfirmView confirmView = new ConfirmView(new Stage(), 
                            nameField.getText().trim(), selectedDate, service, part);
                        confirmView.display();
                        stage.close();
                    } else {
                        statusLabel.setText("Error booking appointment. Please try again!");
                        statusLabel.setStyle("-fx-text-fill: #e74c3c;");
                    }
                } catch (Exception ex) {
                    statusLabel.setText("Error: " + ex.getMessage());
                    statusLabel.setStyle("-fx-text-fill: #e74c3c;");
                    ex.printStackTrace();
                }
            } else {
                statusLabel.setText("Please fill in all required fields correctly!");
                statusLabel.setStyle("-fx-text-fill: #e74c3c;");
            }
        });
        
        cancelButton.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(titleLabel, formGrid, buttonBox, statusLabel);
        
        Scene scene = new Scene(root, 600, 700);
        stage.setScene(scene);
        stage.setTitle("Registration Form");
        stage.setResizable(false);
        stage.show();
    }
}
