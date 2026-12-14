# Quản lý sản phẩm với Spring Boot và Repository Pattern

Dùng JDK 17 trở lên. Mở PowerShell tại thư mục `JavaSpringBoot/example01` và chạy

```powershell
.\mvnw.cmd spring-boot:run
```

Nếu đã cài Maven, có thể dùng `mvn spring-boot:run`. Lần đầu chạy cần tải thư viện. Mở http://localhost:8080/api/products để xem hai sản phẩm mẫu.

## Tiêm phụ thuộc qua constructor

| Lớp nhận phụ thuộc | Interface trong constructor | Lớp Spring cung cấp |
|---|---|---|
| ProductController | IProductService | ProductServiceImpl (@Service) |
| ProductServiceImpl | IProductRepository | JsonProductRepository (@Repository) |

Mỗi lớp chỉ có một constructor nên Spring tự gọi constructor đó mà không cần ghi `@Autowired`.

## Đọc mã theo luồng tạo sản phẩm

1. `controllers/ProductController` nhận POST. Spring chuyển JSON thành `dto/ProductRequest` gồm tên và giá.
2. `services/ProductServiceImpl` kiểm tra tên, bỏ khoảng trắng hai đầu và yêu cầu giá nguyên không âm (VND).
3. Service gọi interface `repository/IProductRepository`. Spring tự truyền đối tượng `JsonProductRepository` vào constructor của service vì lớp này có `@Repository` và triển khai interface trên.
4. Repository đọc `data/products.json`, lấy ID lớn nhất hiện có cộng 1, thêm sản phẩm và ghi lại danh sách. ID lớn nhất đã xóa có thể được dùng lại.
5. Controller trả về HTTP 201 và đối tượng `entities/Product` có ID. Product và ProductRequest là các class Java có thuộc tính private, constructor không tham số, constructor đầy đủ, getter và setter.

## Thử API

Mở cửa sổ PowerShell thứ hai trong cùng thư mục. Chạy lần lượt các lệnh sau. Dòng cuối xóa sản phẩm vừa tạo.

```powershell
$url = 'http://localhost:8080/api/products'
Invoke-RestMethod $url
$p = Invoke-RestMethod $url -Method Post -ContentType 'application/json' -Body '{"name":"USB","price":120000}'
$item = "$url/$($p.id)"
Invoke-RestMethod $item
Invoke-RestMethod $item -Method Put -ContentType 'application/json' -Body '{"name":"USB 32GB","price":150000}'
Get-Content -Encoding UTF8 data/products.json
Invoke-RestMethod $item -Method Delete
```

PUT thay cả tên và giá. DELETE thành công trả 204, không có nội dung. Thử GET lại ID vừa xóa để nhận 404 hoặc POST với giá âm để nhận 400.

## Lưu trữ và kiểm thử

Khi chạy từ `target/classes`, ứng dụng đọc `data/products.json` trong dự án `example01` dù bạn mở VS Code ở thư mục nào. Nếu triển khai JAR riêng, đặt thư mục `data` cạnh JAR hoặc cấu hình đường dẫn tuyệt đối qua `app.products-file`. Nếu file chưa tồn tại, GET trả danh sách rỗng và POST đầu tiên tạo file.

Ví dụ dành cho một tiến trình và danh sách nhỏ vì mỗi lần thay đổi đều ghi lại toàn bộ file. Khi chuyển sang database, có thể viết lớp khác triển khai IProductRepository rồi cấu hình Spring chọn lớp đó.

Chạy `.\mvnw.cmd test` để kiểm thử. ProductApiTests dùng thư mục tạm riêng.
