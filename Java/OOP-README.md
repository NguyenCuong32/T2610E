# Bốn tính chất OOP trong Java

| Tính chất | Project | Điều cần quan sát | Kết quả |
| --- | --- | --- | --- |
| Đóng gói (Encapsulation) | [oop-encapsulation](oop-encapsulation) | `BankAccount` giữ số dư trong trường `private`. Các phương thức nạp và rút kiểm tra số tiền trước khi cập nhật. | Lần rút vượt số dư bị từ chối. Số dư vẫn là 350.000 đồng. |
| Kế thừa (Inheritance) | [oop-inheritance](oop-inheritance) | `Student extends Person`. Hàm tạo gọi `super(name)` và đối tượng `Student` dùng được phương thức `introduce()` của `Person`. | Linh tự giới thiệu và cho biết đang học lớp T2610E. |
| Đa hình (Polymorphism) | [oop-polymorphism](oop-polymorphism) | `Dog` và `Cat` ghi đè `makeSound()`. Cùng một lời gọi qua biến kiểu `Animal` cho kết quả tùy theo đối tượng thực tế. | Chó kêu gâu gâu, mèo kêu meo meo. |
| Trừu tượng (Abstraction) | [oop-abstraction](oop-abstraction) | `Shape` khai báo `area()`. Mỗi lớp con cung cấp công thức riêng và hàm `printArea()` sử dụng chung kiểu `Shape`. | Diện tích hình chữ nhật là 12.00 và hình tròn là 12.57. |

## Chạy demo

Cần JDK 17 trở lên. Trong IDE, mở project bằng tệp `pom.xml` và chạy lớp `com.fpt.Main`.

Nếu dùng Maven trong terminal, chạy từ thư mục gốc của repository:

```powershell
cd Java/oop-encapsulation
mvn compile
java -cp target/classes com.fpt.Main
```

Nếu chỉ cài JDK, chạy trong thư mục project:

```powershell
New-Item -ItemType Directory -Force target/classes | Out-Null
javac --release 17 -encoding UTF-8 -d target/classes src/main/java/com/fpt/*.java
java -cp target/classes com.fpt.Main
```

Đổi tên thư mục project ở lệnh `cd` để chạy các demo còn lại.
