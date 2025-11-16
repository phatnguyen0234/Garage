package com.garage.ui;

import com.garage.model.Invoice;
import com.garage.service.InvoiceService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

/**
 * InvoiceListView class - Displays list of invoices
 * Step 17: StatisticView class calls InvoiceListView class
 * Step 18: InvoiceListView class calls Invoice class
 * Step 21: InvoiceListView displays to Management staff
 * Step 23: InvoiceListView class calls InvoiceView class
 */
public class InvoiceListView {
    private Stage stage;
    private String itemName; // Service or Part name
    private String itemType; // "Service" or "Part"
    private InvoiceService invoiceService;
    
    public InvoiceListView(Stage stage, String itemName, String itemType) {
        this.stage = stage;
        this.itemName = itemName;
        this.itemType = itemType;
        this.invoiceService = new InvoiceService();
    }
    
    /**
     * Displays the invoice list view
     */
    public void display() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label("Danh Sách Hóa Đơn - " + itemName);
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Step 18: InvoiceListView class calls Invoice class
        // Step 19: Invoice class implements SearchInvoice() function
        // Step 20: Invoice class returns result to InvoiceListView class
        // Step 21: InvoiceListView displays to Management staff
        
        TableView<Invoice> invoiceTable = new TableView<>();
        
        TableColumn<Invoice, String> invIdCol = new TableColumn<>("Mã HĐ");
        invIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        invIdCol.setPrefWidth(100);
        
        TableColumn<Invoice, String> invCustomerCol = new TableColumn<>("Khách hàng");
        invCustomerCol.setCellValueFactory(new PropertyValueFactory<>("nameCustomer"));
        invCustomerCol.setPrefWidth(150);
        
        TableColumn<Invoice, java.sql.Date> invDateCol = new TableColumn<>("Ngày");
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
        
        // Load invoices
        List<Invoice> invoices;
        if (itemType.equals("Service")) {
            invoices = invoiceService.SearchInvoice(itemName);
        } else {
            invoices = invoiceService.SearchInvoiceByPart(itemName);
        }
        invoiceTable.getItems().addAll(invoices);
        
        Button backButton = new Button("Quay lại");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 8 20;");
        backButton.setOnAction(e -> stage.close());
        
        // Step 22: Management staff clicks an invoice on InvoiceListView interface
        // Step 23: InvoiceListView class calls InvoiceView class
        invoiceTable.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && invoiceTable.getSelectionModel().getSelectedItem() != null) {
                Invoice selected = invoiceTable.getSelectionModel().getSelectedItem();
                InvoiceView invoiceView = new InvoiceView(new Stage(), selected.getId());
                invoiceView.display();
            }
        });
        
        root.getChildren().addAll(titleLabel, invoiceTable, backButton);
        
        Scene scene = new Scene(root, 700, 500);
        stage.setScene(scene);
        stage.setTitle("Danh Sách Hóa Đơn");
        stage.show();
    }
}

