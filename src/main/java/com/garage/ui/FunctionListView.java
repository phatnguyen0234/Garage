package com.garage.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FunctionListView class - Displays function selection for management staff
 * Step 2: MainView class calls FunctionListView class
 * Step 3: FunctionListView class displays to Management staff
 * Step 5: FunctionListView class calls DateView class
 */
public class FunctionListView {
    private Stage stage;
    
    public FunctionListView(Stage stage) {
        this.stage = stage;
    }
    
    /**
     * Step 3: FunctionListView class displays to Management staff
     */
    public void display() {
        VBox root = new VBox(30);
        root.setPadding(new Insets(50));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label("Select Report Type");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label subtitleLabel = new Label("Select the report type you want to view:");
        subtitleLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");
        
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton serviceRadio = new RadioButton("Service Statistics By Revenue");
        serviceRadio.setToggleGroup(typeGroup);
        serviceRadio.setSelected(true);
        serviceRadio.setStyle("-fx-font-size: 16px;");
        
        RadioButton partRadio = new RadioButton("Parts Statistics By Revenue");
        partRadio.setToggleGroup(typeGroup);
        partRadio.setStyle("-fx-font-size: 16px;");
        
        VBox radioBox = new VBox(15);
        radioBox.setAlignment(Pos.CENTER_LEFT);
        radioBox.getChildren().addAll(serviceRadio, partRadio);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button nextButton = new Button("Next");
        nextButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 150;");
        
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 150;");
        
        buttonBox.getChildren().addAll(nextButton, backButton);
        
        // Step 4: Management staff chooses service/part statistics by revenue on FunctionListView interface
        // Step 5: FunctionListView class calls DateView class
        nextButton.setOnAction(e -> {
            String selectedType = serviceRadio.isSelected() ? "Service" : "Part";
            DateView dateView = new DateView(new Stage(), false);
            dateView.setStatType(selectedType);
            dateView.display();
            stage.close();
        });
        
        backButton.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(titleLabel, subtitleLabel, radioBox, buttonBox);
        
        Scene scene = new Scene(root, 500, 350);
        stage.setScene(scene);
        stage.setTitle("Select Report Type");
        stage.setResizable(false);
        stage.show();
    }
}
