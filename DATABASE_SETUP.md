# Hướng Dẫn Cài Đặt Database cho XAMPP

## Yêu cầu
- XAMPP đã được cài đặt
- MySQL service trong XAMPP đang chạy

## Các bước cài đặt

### 1. Khởi động MySQL trong XAMPP
1. Mở XAMPP Control Panel
2. Click "Start" cho MySQL service
3. Đảm bảo MySQL đang chạy (màu xanh)

### 2. Cấu hình Database Connection
File `DatabaseConnection.java` đã được cấu hình sẵn cho XAMPP:
- **URL**: `jdbc:mysql://localhost:3306/garage_db`
- **Username**: `root`
- **Password**: `` (trống - mặc định của XAMPP)

Nếu bạn đã thay đổi password MySQL trong XAMPP, hãy sửa trong file:
`src/main/java/com/garage/database/DatabaseConnection.java`

### 3. Database tự động khởi tạo
Khi chạy ứng dụng lần đầu, database sẽ tự động được tạo với:
- Database: `garage_db`
- Tất cả các bảng cần thiết
- Dữ liệu mẫu (services và parts)

### 4. Kiểm tra kết nối
Nếu gặp lỗi kết nối:
1. Kiểm tra MySQL đang chạy trong XAMPP
2. Kiểm tra port 3306 không bị chiếm bởi ứng dụng khác
3. Kiểm tra username/password trong `DatabaseConnection.java`

### 5. Xem database trong phpMyAdmin
1. Mở XAMPP Control Panel
2. Click "Admin" bên cạnh MySQL
3. Chọn database `garage_db` để xem các bảng và dữ liệu

## Cấu trúc Database

### Các bảng chính:
- `tblCustomer` - Thông tin khách hàng
- `Appointment` - Lịch hẹn
- `tblDate` - Ngày tháng
- `tblService` - Dịch vụ
- `tblPart` - Phụ tùng
- `tblInvoice` - Hóa đơn
- `tblService_Used` - Dịch vụ đã sử dụng
- `tblPart_Used` - Phụ tùng đã sử dụng
- `ServiceStat` - Thống kê dịch vụ
- `PartStat` - Thống kê phụ tùng

## Troubleshooting

### Lỗi: "Access denied for user 'root'@'localhost'"
- Kiểm tra password MySQL trong XAMPP
- Sửa password trong `DatabaseConnection.java`

### Lỗi: "Unknown database 'garage_db'"
- Database sẽ tự động được tạo khi chạy ứng dụng
- Đảm bảo MySQL đang chạy trước khi chạy ứng dụng

### Lỗi: "Communications link failure"
- Kiểm tra MySQL service đang chạy trong XAMPP
- Kiểm tra firewall không chặn port 3306

