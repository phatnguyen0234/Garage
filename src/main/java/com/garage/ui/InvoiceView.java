package com.garage.ui;

import com.garage.model.Invoice;
import com.garage.service.InvoiceService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * InvoiceView class - Displays invoice details
 * Step 23: InvoiceListView class calls InvoiceView class
 * Step 24: InvoiceView class calls Invoice class
 * Step 25: Invoice class implements GetInvoice() function
 * Step 26: Invoice class returns result to InvoiceView class
 * Step 27: InvoiceView displays to Management staff
 */
public class InvoiceView {
    private Stage stage;
    private String invoiceId;
    private InvoiceService invoiceService;
    
    public InvoiceView(Stage stage, String invoiceId) {
        this.stage = stage;
        this.invoiceId = invoiceId;
        this.invoiceService = new InvoiceService();
    }
    
    /**
     * Displays the invoice detail view
     */
    public void display() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label titleLabel = new Label("Chi Tiết Hóa Đơn");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Step 24: InvoiceView class calls Invoice class
        // Step 25: Invoice class implements GetInvoice() function
        // Step 26: Invoice class returns result to InvoiceView class
        Invoice invoice = invoiceService.GetInvoice(invoiceId);
        
        VBox detailBox = new VBox(15);
        detailBox.setAlignment(Pos.CENTER_LEFT);
        detailBox.setPadding(new Insets(20));
        detailBox.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        
        if (invoice != null) {
            TextArea detailText = new TextArea();
            detailText.setEditable(false);
            detailText.setPrefRowCount(10);
            detailText.setPrefWidth(500);
            detailText.setText(String.format(
                "Mã Hóa Đơn: %s\n" +
                "Khách hàng: %s\n" +
                "Nhân viên: %s\n" +
                "Ngày: %s\n" +
                "Tổng tiền: %,.2f VNĐ\n" +
                "Phương thức thanh toán: %s\n" +
                "Trạng thái: %s",
                invoice.getId(),
                invoice.getNameCustomer() != null ? invoice.getNameCustomer() : "N/A",
                invoice.getNameStaff() != null ? invoice.getNameStaff() : "N/A",
                invoice.getDate() != null ? invoice.getDate().toString() : "N/A",
                invoice.getTotal(),
                invoice.getPaymentMethod() != null ? invoice.getPaymentMethod() : "N/A",
                invoice.getStatus() != null ? invoice.getStatus() : "N/A"
            ));
            detailBox.getChildren().add(detailText);
        } else {
            Label errorLabel = new Label("Không tìm thấy hóa đơn!");
            errorLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 16px;");
            detailBox.getChildren().add(errorLabel);
        }
        
        Button closeButton = new Button("Đóng");
        closeButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 15 40; -fx-pref-width: 200;");
        closeButton.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(titleLabel, detailBox, closeButton);
        
        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Chi Tiết Hóa Đơn");
        stage.setResizable(false);
        
        // Step 27: InvoiceView displays to Management staff
        stage.show();
    }
}

