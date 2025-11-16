package com.garage.ui;

import com.garage.controller.StatisticsController;
import com.garage.model.Invoice;
import com.garage.model.PartStat;
import com.garage.model.ServiceStat;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 * JavaFX view for management staff statistics
 */
public class StatisticsView {
    private Stage stage;
    private StatisticsController statisticsController;
    private String currentStatType = "Service"; // "Service" or "Part"
    
    public StatisticsView(Stage stage) {
        this.stage = stage;
        this.statisticsController = new StatisticsController();
    }
    
    /**
     * Shows the statistics view
     */
    public void show() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Title
        Label titleLabel = new Label("Thống Kê Dịch Vụ & Phụ Tùng");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Statistics type selection
        HBox typeBox = new HBox(15);
        typeBox.setAlignment(Pos.CENTER);
        Label typeLabel = new Label("Loại thống kê:");
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton serviceRadio = new RadioButton("Dịch vụ");
        serviceRadio.setToggleGroup(typeGroup);
        serviceRadio.setSelected(true);
        RadioButton partRadio = new RadioButton("Phụ tùng");
        partRadio.setToggleGroup(typeGroup);
        typeBox.getChildren().addAll(typeLabel, serviceRadio, partRadio);
        
        // Date range selection
        HBox dateBox = new HBox(15);
        dateBox.setAlignment(Pos.CENTER);
        Label startDateLabel = new Label("Từ ngày:");
        DatePicker startDatePicker = new DatePicker();
        startDatePicker.setValue(LocalDate.now().minusMonths(1));
        Label endDateLabel = new Label("Đến ngày:");
        DatePicker endDatePicker = new DatePicker();
        endDatePicker.setValue(LocalDate.now());
        Button viewButton = new Button("Xem thống kê");
        viewButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 8 20;");
        dateBox.getChildren().addAll(startDateLabel, startDatePicker, endDateLabel, endDatePicker, viewButton);
        
        // Statistics table
        TableView<ServiceStat> serviceTable = new TableView<>();
        TableView<PartStat> partTable = new TableView<>();
        
        // Service table columns
        TableColumn<ServiceStat, String> serviceNameCol = new TableColumn<>("Tên dịch vụ");
        serviceNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        serviceNameCol.setPrefWidth(200);
        
        TableColumn<ServiceStat, Double> serviceRevenueCol = new TableColumn<>("Doanh thu");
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
        
        TableColumn<ServiceStat, Integer> serviceTimeCol = new TableColumn<>("Số lần sử dụng");
        serviceTimeCol.setCellValueFactory(new PropertyValueFactory<>("timeUsed"));
        serviceTimeCol.setPrefWidth(150);
        
        serviceTable.getColumns().add(serviceNameCol);
        serviceTable.getColumns().add(serviceRevenueCol);
        serviceTable.getColumns().add(serviceTimeCol);
        
        // Part table columns
        TableColumn<PartStat, String> partNameCol = new TableColumn<>("Tên phụ tùng");
        partNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        partNameCol.setPrefWidth(200);
        
        TableColumn<PartStat, Double> partRevenueCol = new TableColumn<>("Doanh thu");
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
        
        TableColumn<PartStat, Integer> partTimeCol = new TableColumn<>("Số lần sử dụng");
        partTimeCol.setCellValueFactory(new PropertyValueFactory<>("timeUsed"));
        partTimeCol.setPrefWidth(150);
        
        partTable.getColumns().add(partNameCol);
        partTable.getColumns().add(partRevenueCol);
        partTable.getColumns().add(partTimeCol);
        
        // StackPane to switch between tables
        StackPane tablePane = new StackPane();
        tablePane.getChildren().add(serviceTable);
        serviceTable.setVisible(true);
        partTable.setVisible(false);
        
        // Invoice list (shown when clicking on a stat item)
        VBox invoiceBox = new VBox(10);
        invoiceBox.setVisible(false);
        Label invoiceTitle = new Label("Danh sách hóa đơn:");
        invoiceTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        TableView<Invoice> invoiceTable = new TableView<>();
        
        TableColumn<Invoice, String> invIdCol = new TableColumn<>("Mã HĐ");
        invIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        invIdCol.setPrefWidth(100);
        
        TableColumn<Invoice, String> invCustomerCol = new TableColumn<>("Khách hàng");
        invCustomerCol.setCellValueFactory(new PropertyValueFactory<>("nameCustomer"));
        invCustomerCol.setPrefWidth(150);
        
        TableColumn<Invoice, Date> invDateCol = new TableColumn<>("Ngày");
        invDateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        invDateCol.setPrefWidth(120);
        
        TableColumn<Invoice, Double> invTotalCol = new TableColumn<>("Tổng tiền");
        invTotalCol.setCellValueFactory(new PropertyValueFactory<>("total"));
        invTotalCol.setPrefWidth(120);
        invTotalCol.setCellFactory(column -> new TableCell<Invoice, Double>() {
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
        
        TableColumn<Invoice, String> invStatusCol = new TableColumn<>("Trạng thái");
        invStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        invStatusCol.setPrefWidth(100);
        
        invoiceTable.getColumns().add(invIdCol);
        invoiceTable.getColumns().add(invCustomerCol);
        invoiceTable.getColumns().add(invDateCol);
        invoiceTable.getColumns().add(invTotalCol);
        invoiceTable.getColumns().add(invStatusCol);
        invoiceBox.getChildren().addAll(invoiceTitle, invoiceTable);
        
        // Invoice detail view
        VBox detailBox = new VBox(10);
        detailBox.setVisible(false);
        detailBox.setPadding(new Insets(10));
        detailBox.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7;");
        Label detailTitle = new Label("Chi tiết hóa đơn:");
        detailTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        TextArea detailText = new TextArea();
        detailText.setEditable(false);
        detailText.setPrefRowCount(10);
        detailBox.getChildren().addAll(detailTitle, detailText);
        
        // Event handlers
        serviceRadio.setOnAction(e -> {
            currentStatType = "Service";
            tablePane.getChildren().clear();
            tablePane.getChildren().add(serviceTable);
            serviceTable.setVisible(true);
            partTable.setVisible(false);
            invoiceBox.setVisible(false);
            detailBox.setVisible(false);
        });
        
        partRadio.setOnAction(e -> {
            currentStatType = "Part";
            tablePane.getChildren().clear();
            tablePane.getChildren().add(partTable);
            serviceTable.setVisible(false);
            partTable.setVisible(true);
            invoiceBox.setVisible(false);
            detailBox.setVisible(false);
        });
        
        viewButton.setOnAction(e -> {
            try {
                Date startDate = Date.valueOf(startDatePicker.getValue());
                Date endDate = Date.valueOf(endDatePicker.getValue());
                
                if (currentStatType.equals("Service")) {
                    List<ServiceStat> stats = statisticsController.getServiceStatistics(startDate, endDate);
                    serviceTable.getItems().clear();
                    serviceTable.getItems().addAll(stats);
                } else {
                    List<PartStat> stats = statisticsController.getPartStatistics(startDate, endDate);
                    partTable.getItems().clear();
                    partTable.getItems().addAll(stats);
                }
            } catch (Exception ex) {
                showAlert("Lỗi", "Không thể lấy thống kê: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
        
        serviceTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1 && serviceTable.getSelectionModel().getSelectedItem() != null) {
                ServiceStat selected = serviceTable.getSelectionModel().getSelectedItem();
                List<Invoice> invoices = statisticsController.getInvoicesByService(selected.getName());
                invoiceTable.getItems().clear();
                invoiceTable.getItems().addAll(invoices);
                invoiceBox.setVisible(true);
                detailBox.setVisible(false);
            }
        });
        
        partTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1 && partTable.getSelectionModel().getSelectedItem() != null) {
                PartStat selected = partTable.getSelectionModel().getSelectedItem();
                List<Invoice> invoices = statisticsController.getInvoicesByPart(selected.getName());
                invoiceTable.getItems().clear();
                invoiceTable.getItems().addAll(invoices);
                invoiceBox.setVisible(true);
                detailBox.setVisible(false);
            }
        });
        
        invoiceTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && invoiceTable.getSelectionModel().getSelectedItem() != null) {
                Invoice selected = invoiceTable.getSelectionModel().getSelectedItem();
                Invoice detail = statisticsController.getInvoiceDetails(selected.getId());
                if (detail != null) {
                    detailText.setText(String.format(
                        "Mã HĐ: %s\nKhách hàng: %s\nNhân viên: %s\nNgày: %s\nTổng tiền: %,.2f\nPhương thức thanh toán: %s\nTrạng thái: %s",
                        detail.getId(), detail.getNameCustomer(), detail.getNameStaff(),
                        detail.getDate(), detail.getTotal(), detail.getPaymentMethod(), detail.getStatus()
                    ));
                    detailBox.setVisible(true);
                }
            }
        });
        
        root.getChildren().addAll(titleLabel, typeBox, dateBox, tablePane, invoiceBox, detailBox);
        
        Scene scene = new Scene(root, 900, 700);
        stage.setScene(scene);
        stage.setTitle("Thống Kê - Garage Management System");
        stage.show();
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

