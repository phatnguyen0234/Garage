package com.garage.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * MainView class - Customer Home Page
 * Step 1: Customer selects appointment booking menu
 */
public class MainView {
    private Stage stage;
    
    public MainView(Stage stage) {
        this.stage = stage;
    }
    
    /**
     * Displays the Customer Home Page
     */
    public void display() {
        VBox root = new VBox(30);
        root.setPadding(new Insets(50));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titleLabel = new Label("Customer Home Page");
        titleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Step 1: Customer selects "The appointment booking" button
        Button appointmentButton = new Button("The appointment booking");
        appointmentButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 300;");
        appointmentButton.setOnAction(e -> {
            // Step 2: MainView calls DateView (Date and time list)
            DateView dateView = new DateView(new Stage());
            dateView.display();
        });
        
        // Management staff button
        Button staffButton = new Button("View Statistics (Management Staff)");
        staffButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 300;");
        staffButton.setOnAction(e -> {
            FunctionListView functionListView = new FunctionListView(new Stage());
            functionListView.display();
        });
        
        Button exitButton = new Button("Exit");
        exitButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 300;");
        exitButton.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(titleLabel, appointmentButton, staffButton, exitButton);
        
        Scene scene = new Scene(root, 500, 400);
        stage.setScene(scene);
        stage.setTitle("Garage Management System");
        stage.setResizable(false);
        stage.show();
    }
}
