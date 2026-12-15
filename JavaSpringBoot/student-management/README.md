# Student Management

## Lưu trữ dữ liệu

Dữ liệu được lưu trong file `data/students.json`. Thư mục và file sẽ được tự động tạo khi thêm học sinh lần đầu.

## Chạy ứng dụng

```powershell
.\mvnw.cmd spring-boot:run
```

Trong VS Code, hãy mở trực tiếp thư mục `student-management`, chọn `Maven > Reload Projects`, sau đó chạy class `StudentManagementApplication` bằng Run Java. Không chạy file `.java` bằng lệnh `java` trực tiếp vì cách đó không nạp dependency Spring Boot.

API chạy tại `http://localhost:8080`.

## API chính

- `GET /api/students?name=an`: danh sách/tìm theo tên
- `GET /api/students/{id}`: xem chi tiết
- `POST /api/students`: thêm học sinh
- `PUT /api/students/{id}`: cập nhật
- `DELETE /api/students/{id}`: xóa

Ví dụ body:

```json
{"fullName":"Nguyễn Văn An","email":"an@example.com","dateOfBirth":"2010-05-20","className":"10A1"}
```

