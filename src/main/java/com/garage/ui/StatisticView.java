package com.garage.ui;

import com.garage.model.PartStat;
import com.garage.model.ServiceStat;
import com.garage.service.InvoiceService;
import com.garage.service.PartStatService;
import com.garage.service.ServiceStatService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Date;
import java.util.List;

/**
 * StatisticView class - Displays statistics
 * Step 11: DateView class calls StatisticView class
 * Step 12: StatisticView class calls ServiceStat/PartStat class
 * Step 15: StatisticView displays to Management staff
 * Step 17: StatisticView class calls InvoiceListView class
 */
public class StatisticView {
    private Stage stage;
    private Date dateStart;
    private Date dateEnd;
    private String statType; // "Service" or "Part"
    private ServiceStatService serviceStatService;
    private PartStatService partStatService;
    private InvoiceService invoiceService;
    
    public StatisticView(Stage stage, Date dateStart, Date dateEnd, String statType) {
        this.stage = stage;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
        this.statType = statType;
        this.serviceStatService = new ServiceStatService();
        this.partStatService = new PartStatService();
        this.invoiceService = new InvoiceService();
    }
    
    /**
     * Displays the statistics view
     */
    public void display() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label(statType.equals("Service") ? "Service Statistics" : "Parts Statistics");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Step 12: StatisticView class calls ServiceStat/PartStat class
        // Step 13: ServiceStat/PartStat class implements GetStat() function
        // Step 14: ServiceStat/PartStat class returns result to StatisticView class
        // Step 15: StatisticView displays to Management staff
        
        TableView<ServiceStat> serviceTable = new TableView<>();
        TableView<PartStat> partTable = new TableView<>();
        
        // Service table columns
        TableColumn<ServiceStat, String> serviceNameCol = new TableColumn<>("Service Name");
        serviceNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        serviceNameCol.setPrefWidth(200);
        
        TableColumn<ServiceStat, Double> serviceRevenueCol = new TableColumn<>("Revenue");
        serviceRevenueCol.setCellValueFactory(new PropertyValueFactory<>("revenue"));
        serviceRevenueCol.setPrefWidth(150);
        serviceRevenueCol.setCellFactory(column -> new TableCell<ServiceStat, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("%,.2f", item));
                }
            }
        });
        
        TableColumn<ServiceStat, Integer> serviceTimeCol = new TableColumn<>("Times of Use");
        serviceTimeCol.setCellValueFactory(new PropertyValueFactory<>("timeUsed"));
        serviceTimeCol.setPrefWidth(150);
        
        serviceTable.getColumns().add(serviceNameCol);
        serviceTable.getColumns().add(serviceRevenueCol);
        serviceTable.getColumns().add(serviceTimeCol);
        
        // Part table columns
        TableColumn<PartStat, String> partNameCol = new TableColumn<>("Part Name");
        partNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        partNameCol.setPrefWidth(200);
        
        TableColumn<PartStat, Double> partRevenueCol = new TableColumn<>("Revenue");
        partRevenueCol.setCellValueFactory(new PropertyValueFactory<>("revenue"));
        partRevenueCol.setPrefWidth(150);
        partRevenueCol.setCellFactory(column -> new TableCell<PartStat, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("%,.2f", item));
                }
            }
        });
        
        TableColumn<PartStat, Integer> partTimeCol = new TableColumn<>("Times of Use");
        partTimeCol.setCellValueFactory(new PropertyValueFactory<>("timeUsed"));
        partTimeCol.setPrefWidth(150);
        
        partTable.getColumns().add(partNameCol);
        partTable.getColumns().add(partRevenueCol);
        partTable.getColumns().add(partTimeCol);
        
        // Load data
        if (statType.equals("Service")) {
            List<ServiceStat> stats = serviceStatService.GetStat(dateStart, dateEnd);
            serviceTable.getItems().addAll(stats);
            System.out.println("Loaded " + stats.size() + " service statistics");
        } else {
            List<PartStat> stats = partStatService.GetStat(dateStart, dateEnd);
            partTable.getItems().addAll(stats);
            System.out.println("Loaded " + stats.size() + " part statistics");
        }
        
        StackPane tablePane = new StackPane();
        if (statType.equals("Service")) {
            tablePane.getChildren().add(serviceTable);
            serviceTable.setVisible(true);
            partTable.setVisible(false);
        } else {
            tablePane.getChildren().add(partTable);
            serviceTable.setVisible(false);
            partTable.setVisible(true);
        }
        
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 8 20;");
        backButton.setOnAction(e -> stage.close());
        
        // Step 16: Management staff clicks a service/part on StatisticView interface
        // Step 17: StatisticView class calls InvoiceListView class
        serviceTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1 && serviceTable.getSelectionModel().getSelectedItem() != null) {
                ServiceStat selected = serviceTable.getSelectionModel().getSelectedItem();
                InvoiceListView invoiceListView = new InvoiceListView(new Stage(), selected.getName(), "Service");
                invoiceListView.display();
            }
        });
        
        partTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1 && partTable.getSelectionModel().getSelectedItem() != null) {
                PartStat selected = partTable.getSelectionModel().getSelectedItem();
                InvoiceListView invoiceListView = new InvoiceListView(new Stage(), selected.getName(), "Part");
                invoiceListView.display();
            }
        });
        
        root.getChildren().addAll(titleLabel, tablePane, backButton);
        
        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Statistics");
        stage.show();
    }
}
