package com.garage.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

/**
 * ConfirmView class - Customer successfully registered
 * Step 14: FormView class calls ConfirmView class
 * Step 15: ConfirmView class displays to Customer
 */
public class ConfirmView {
    private Stage stage;
    private String customerName;
    private LocalDate appointmentDate;
    private String service;
    private String part;
    
    public ConfirmView(Stage stage, String customerName, LocalDate appointmentDate, 
                      String service, String part) {
        this.stage = stage;
        this.customerName = customerName;
        this.appointmentDate = appointmentDate;
        this.service = service;
        this.part = part;
    }
    
    /**
     * Step 15: ConfirmView class displays to Customer - Customer successfully registered
     */
    public void display() {
        VBox root = new VBox(30);
        root.setPadding(new Insets(50));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label("Customer successfully registered");
        titleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");
        
        VBox infoBox = new VBox(15);
        infoBox.setAlignment(Pos.CENTER_LEFT);
        infoBox.setPadding(new Insets(20));
        infoBox.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        
        Label nameLabel = new Label("Customer: " + customerName);
        nameLabel.setStyle("-fx-font-size: 16px;");
        
        Label dateLabel = new Label("Date: " + appointmentDate.toString());
        dateLabel.setStyle("-fx-font-size: 16px;");
        
        Label serviceLabel = new Label("Service: " + (service.isEmpty() ? "None" : service));
        serviceLabel.setStyle("-fx-font-size: 16px;");
        
        Label partLabel = new Label("Part: " + (part.isEmpty() ? "None" : part));
        partLabel.setStyle("-fx-font-size: 16px;");
        
        infoBox.getChildren().addAll(nameLabel, dateLabel, serviceLabel, partLabel);
        
        Button backButton = new Button("Back to menu");
        backButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 200;");
        backButton.setOnAction(e -> {
            stage.close();
            // Return to main menu
            MainView mainView = new MainView(new Stage());
            mainView.display();
        });
        
        root.getChildren().addAll(titleLabel, infoBox, backButton);
        
        Scene scene = new Scene(root, 500, 400);
        stage.setScene(scene);
        stage.setTitle("Customer successfully registered");
        stage.setResizable(false);
        stage.show();
    }
}
