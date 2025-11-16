# Hệ Thống Quản Lý Garage

Hệ thống quản lý garage được xây dựng bằng Java và JavaFX, sử dụng Maven để quản lý dependencies và MySQL làm cơ sở dữ liệu.

## Yêu cầu hệ thống

- Java 11 hoặc cao hơn
- Maven 3.6+
- MySQL Server (XAMPP)
- JavaFX SDK 17+

## Cài đặt

### 1. Cài đặt MySQL

Đảm bảo MySQL đang chạy trong XAMPP:
- Mở XAMPP Control Panel
- Start MySQL service

### 2. Cấu hình Database

File `DatabaseConnection.java` mặc định sử dụng:
- URL: `jdbc:mysql://localhost:3306/garage_db`
- Username: `root`
- Password: `` (trống)

Nếu cấu hình khác, sửa trong file `src/main/java/com/garage/database/DatabaseConnection.java`

### 3. Build và chạy ứng dụng

```bash
# Build project
mvn clean compile

# Chạy ứng dụng
mvn javafx:run
```

Hoặc chạy trực tiếp:
```bash
java -cp target/classes com.garage.Main
```

## Cấu trúc dự án

```
src/main/java/com/garage/
├── Main.java                    # Main application entry point
├── database/
│   ├── DatabaseConnection.java  # Database connection utility
│   └── DatabaseInitializer.java # Database schema initialization
├── model/                       # Entity classes
│   ├── Customer.java
│   ├── Appointment.java
│   ├── DateEntity.java
│   ├── Service.java
│   ├── Part.java
│   ├── Invoice.java
│   ├── ServiceStat.java
│   └── PartStat.java
├── dao/                         # Data Access Objects
│   ├── CustomerDAO.java
│   ├── AppointmentDAO.java
│   ├── ServiceDAO.java
│   ├── PartDAO.java
│   ├── DateDAO.java
│   ├── InvoiceDAO.java
│   └── StatisticsDAO.java
├── controller/                  # Business logic controllers
│   ├── AppointmentController.java
│   └── StatisticsController.java
└── ui/                          # JavaFX UI views
    ├── AppointmentBookingView.java
    └── StatisticsView.java
```

## Chức năng

### Module 1: Đặt Lịch Hẹn (Khách hàng)

Luồng hoạt động:
1. Chọn menu "Đặt Lịch Hẹn"
2. Chọn ngày và giờ
3. Nhập thông tin cá nhân (tên, địa chỉ, SĐT, email, username, password)
4. Chọn dịch vụ và phụ tùng (tùy chọn)
5. Xác nhận → Hệ thống lưu vào database

### Module 2: Xem Thống Kê (Nhân viên quản lý)

Luồng hoạt động:
1. Chọn menu "Xem Thống Kê"
2. Chọn loại thống kê (Dịch vụ hoặc Phụ tùng)
3. Chọn khoảng thời gian (từ ngày - đến ngày)
4. Xem danh sách thống kê theo doanh thu
5. Click vào một dịch vụ/phụ tùng để xem chi tiết
6. Xem danh sách hóa đơn chứa dịch vụ/phụ tùng đó
7. Double-click vào hóa đơn để xem chi tiết

## Database Schema

Hệ thống tự động tạo các bảng sau khi chạy lần đầu:
- `tblCustomer` - Thông tin khách hàng
- `tblDate` - Ngày tháng
- `tblDate_Booked` - Ngày đã đặt
- `Appointment` - Lịch hẹn
- `tblService` - Dịch vụ
- `tblPart` - Phụ tùng
- `tblInvoice` - Hóa đơn
- `tblService_Used` - Dịch vụ đã sử dụng
- `tblPart_Used` - Phụ tùng đã sử dụng
- `ServiceStat` - Thống kê dịch vụ
- `PartStat` - Thống kê phụ tùng
- Và các bảng khác...

## Ghi chú

- Database sẽ được tự động khởi tạo khi chạy ứng dụng lần đầu
- Dữ liệu mẫu (services và parts) sẽ được tự động thêm vào
- Đảm bảo MySQL đang chạy trước khi khởi động ứng dụng

