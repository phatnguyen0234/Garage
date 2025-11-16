package com.garage.ui;

import com.garage.service.DateService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

/**
 * DateView class - Date and time list
 * Step 2: MainView calls DateView
 * Step 3: DateView calls Date class
 * Step 6: DateView displays to Customer/Management staff
 */
public class DateView {
    private Stage stage;
    private DateService dateService;
    private boolean isForCustomer; // true for customer booking, false for management statistics
    private String statType; // "Service" or "Part" for management statistics
    
    public DateView(Stage stage) {
        this.stage = stage;
        this.dateService = new DateService();
        this.isForCustomer = true; // Default for customer
    }
    
    public DateView(Stage stage, boolean isForCustomer) {
        this.stage = stage;
        this.dateService = new DateService();
        this.isForCustomer = isForCustomer;
    }
    
    public void setStatType(String statType) {
        this.statType = statType;
    }
    
    /**
     * Displays the date and time list
     */
    public void display() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label(isForCustomer ? "Date and time list" : "Start and end Date List");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Step 3: DateView calls Date class
        // Step 4: Date class implements GetDateList() function
        // Step 5: Date class returns result to DateView
        // Step 6: DateView displays to Customer/Management staff
        if (isForCustomer) {
            // Customer: Single date picker
            Label dateLabel = new Label("Select Date:");
            DatePicker datePicker = new DatePicker();
            datePicker.setValue(LocalDate.now());
            datePicker.setPrefWidth(300);
            
            Label timeLabel = new Label("Select Time:");
            ComboBox<String> timeCombo = new ComboBox<>();
            timeCombo.setPrefWidth(300);
            timeCombo.getItems().addAll("09:00", "10:00", "11:00", "14:00", "15:00", "16:00", "17:00");
            
            Button nextButton = new Button("Next");
            nextButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
            nextButton.setPrefWidth(150);
            
            Button backButton = new Button("Back");
            backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
            backButton.setPrefWidth(150);
            
            // Step 7: Customer clicks a date and time on DateView interface
            // Step 8: DateView class calls FormView class
            nextButton.setOnAction(e -> {
                if (datePicker.getValue() != null) {
                    FormView formView = new FormView(new Stage(), datePicker.getValue());
                    formView.display();
                    stage.close();
                }
            });
            
            backButton.setOnAction(e -> stage.close());
            
            root.getChildren().addAll(titleLabel, dateLabel, datePicker, timeLabel, timeCombo, nextButton, backButton);
        } else {
            // Management: Date range picker
            Label startDateLabel = new Label("Start Date:");
            DatePicker startDatePicker = new DatePicker();
            startDatePicker.setValue(LocalDate.now().minusMonths(1));
            startDatePicker.setPrefWidth(300);
            
            Label endDateLabel = new Label("End Date:");
            DatePicker endDatePicker = new DatePicker();
            endDatePicker.setValue(LocalDate.now());
            endDatePicker.setPrefWidth(300);
            
            Button nextButton = new Button("View Statistics");
            nextButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
            nextButton.setPrefWidth(150);
            
            Button backButton = new Button("Back");
            backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 30;");
            backButton.setPrefWidth(150);
            
            // Step 10: Management staff chooses start and end date on DateView interface
            // Step 11: DateView class calls StatisticView class
            nextButton.setOnAction(e -> {
                if (startDatePicker.getValue() != null && endDatePicker.getValue() != null) {
                    StatisticView statisticView = new StatisticView(new Stage(), 
                        java.sql.Date.valueOf(startDatePicker.getValue()),
                        java.sql.Date.valueOf(endDatePicker.getValue()),
                        statType != null ? statType : "Service");
                    statisticView.display();
                    stage.close();
                }
            });
            
            backButton.setOnAction(e -> stage.close());
            
            root.getChildren().addAll(titleLabel, startDateLabel, startDatePicker, 
                endDateLabel, endDatePicker, nextButton, backButton);
        }
        
        Scene scene = new Scene(root, 500, 450);
        stage.setScene(scene);
        stage.setTitle(isForCustomer ? "Date and time list" : "Start and end Date List");
        stage.setResizable(false);
        stage.show();
    }
}
