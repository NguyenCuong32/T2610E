# Kho Việt

Ứng dụng React quản lý cửa hàng dùng API JavaSpringBoot/example02. Môi trường đã kiểm tra là Node.js 22.18 và JDK 25.

## Chạy trên Windows

Từ thư mục gốc T2610E, mở hai cửa sổ PowerShell.

**Spring Boot**

```powershell
Set-Location JavaSpringBoot/example02
.\mvnw.cmd spring-boot:run
```

**React**

```powershell
Set-Location Webs
npm.cmd ci
npm.cmd run dev
```

Mở địa chỉ Vite in ra, thường là http://localhost:5173. Các thao tác ghi thay đổi trực tiếp dữ liệu shop.json của máy chủ đang kết nối.

Vite chuyển /api đến http://127.0.0.1:8081. Để đổi máy chủ, đặt biến môi trường API_TARGET trước khi chạy Vite. Chạy `npm.cmd run build` để tạo dist và `npm.cmd run preview` để xem thử. Khi triển khai dist trên máy chủ riêng, cấu hình reverse proxy /api đến Spring Boot và giữ nguyên tiền tố /api.

## Bảo trì

- src/App.jsx điều phối điều hướng bằng URL hash, tải dữ liệu và mở hộp thoại.
- src/pages chứa bốn trang riêng. Tìm kiếm và lọc chạy trên dữ liệu đã tải.
- src/components chứa bảng, thẻ thống kê, hộp thoại và các trường nhập liệu.
- src/services/http.js xử lý HTTP và lỗi. src/services/shop.js định nghĩa các thao tác theo tài nguyên.
- src/format.js định dạng tiền, mã hiển thị và trạng thái. src/style.css quản lý bố cục và màu sắc.

Ứng dụng tải lại bốn danh sách sau mỗi lần ghi thành công để đồng bộ tồn kho và đơn hàng. Nút tải lại lấy các thay đổi từ phiên khác.
