package com.garage;

import com.garage.database.DatabaseInitializer;
import com.garage.ui.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main application class
 */
public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Initialize database
        try {
            DatabaseInitializer.initializeDatabase();
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Create and display MainView
        MainView mainView = new MainView(primaryStage);
        mainView.display();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}

