# Bốn tính chất OOP trong Java

[Bài tập mở rộng và câu hỏi trắc nghiệm](OOP-EXERCISES.md)

| Tính chất | Project | Điều cần quan sát | Kết quả |
| --- | --- | --- | --- |
| Đóng gói (Encapsulation) | [oop-encapsulation](oop-encapsulation) | `BankAccount` giữ số dư trong trường `private`. Các phương thức nạp và rút kiểm tra số tiền trước khi cập nhật. | Lần rút vượt số dư bị từ chối. Số dư vẫn là 350.000 đồng. |
| Kế thừa (Inheritance) | [oop-inheritance](oop-inheritance) | `Student extends Person`. Hàm tạo gọi `super(name)` và đối tượng `Student` dùng được phương thức `introduce()` của `Person`. | Linh tự giới thiệu và cho biết đang học lớp T2610E. |
| Đa hình (Polymorphism) | [oop-polymorphism](oop-polymorphism) | `Dog` và `Cat` ghi đè `makeSound()`. Cùng một lời gọi qua biến kiểu `Animal` cho kết quả tùy theo đối tượng thực tế. | Chó kêu gâu gâu, mèo kêu meo meo. |
| Trừu tượng (Abstraction) | [oop-abstraction](oop-abstraction) | `Shape` khai báo `area()`. Mỗi lớp con cung cấp công thức riêng và hàm `printArea()` sử dụng chung kiểu `Shape`. | Diện tích hình chữ nhật là 12.00 và hình tròn là 12.57. |

## 1. Đóng gói — Encapsulation

Đóng gói là đặt dữ liệu và các thao tác liên quan trong cùng một lớp rồi kiểm soát cách bên ngoài truy cập dữ liệu. Trong [demo tài khoản ngân hàng](oop-encapsulation/src/main/java/com/fpt/BankAccount.java), trường `balance` có quyền truy cập `private`. Lớp `Main` đọc số dư qua `getBalance()` và thay đổi số dư qua `deposit()` hoặc `withdraw()`. Nhờ vậy, mọi lần rút tiền đều đi qua điều kiện kiểm tra của tài khoản.

![Lệnh rút 400.000 đồng đi qua bước kiểm tra, bị từ chối và giữ số dư 350.000 đồng.](oop-images/encapsulation.svg)

Sau khi nạp 500.000 đồng và rút 150.000 đồng, tài khoản còn 350.000 đồng. Lệnh rút 400.000 đồng ném `IllegalArgumentException` trước khi phép trừ xảy ra. `Main` bắt ngoại lệ rồi in số dư còn lại.

**Thử ngay.** Đổi lần rút cuối thành `withdraw(350_000)`. Dự đoán số dư trước khi chạy lại.

## 2. Kế thừa — Inheritance

Kế thừa cho phép một lớp con sử dụng các thành viên mà lớp cha cho phép truy cập và bổ sung hành vi riêng. Trong [demo sinh viên](oop-inheritance/src/main/java/com/fpt/Student.java), `Student extends Person` thể hiện quan hệ “sinh viên là một người”. `Student` có thể gọi `introduce()` của `Person` và định nghĩa thêm `study()`.

![Student kế thừa Person, gọi hàm tạo lớp cha bằng super và dùng được introduce().](oop-images/inheritance.svg)

Khi tạo `new Student("Linh", "T2610E")`, lời gọi `super(name)` chuyển tên cho hàm tạo `Person` để khởi tạo phần dữ liệu của lớp cha. Sau đó, `student.introduce()` in tên Linh và `student.study()` in tên lớp T2610E.

**Thử ngay.** Tạo thêm một `Student` có tên và tên lớp khác, rồi gọi hai phương thức trên đối tượng mới.

## 3. Đa hình — Polymorphism

Đa hình cho phép dùng chung một kiểu để gọi cùng một phương thức trên các đối tượng thuộc những lớp khác nhau. Trong [demo tiếng kêu](oop-polymorphism/src/main/java/com/fpt/Main.java), mảng `Animal[]` chứa một `Dog` và một `Cat`. Cả hai lớp ghi đè phương thức `makeSound()` bằng `@Override`.

![Lời gọi makeSound() qua kiểu Animal chạy phiên bản của Dog hoặc Cat tùy theo đối tượng thực tế.](oop-images/polymorphism.svg)

```java
Animal[] animals = {new Dog(), new Cat()};
for (Animal animal : animals) {
    animal.makeSound();
}
```

Kiểu khai báo `Animal` cho phép gọi `makeSound()`. Khi chạy, Java chọn phiên bản của `Dog` ở vòng lặp đầu tiên và phiên bản của `Cat` ở vòng lặp thứ hai.

**Thử ngay.** Thêm lớp `Duck extends Animal`, ghi đè `makeSound()` và thêm `new Duck()` vào mảng. Chạy lại với vòng lặp hiện có.

## 4. Trừu tượng — Abstraction

Trừu tượng là biểu diễn những gì bên sử dụng cần biết qua một kiểu chung. Trong [demo hình học](oop-abstraction/src/main/java/com/fpt/Shape.java), lớp trừu tượng `Shape` khai báo rằng mỗi hình cụ thể phải triển khai `area()`. `Rectangle` và `Circle` tự định nghĩa cách tính diện tích của mình.

![Shape khai báo area(). Rectangle dùng chiều rộng nhân chiều cao và Circle dùng pi nhân bình phương bán kính.](oop-images/abstraction.svg)

Hàm `printArea(String name, Shape shape)` chỉ cần gọi `shape.area()`. Cùng hàm đó in diện tích `12.00` cho hình chữ nhật có kích thước 3 × 4 và `12.57` cho hình tròn có bán kính 2. Ví dụ này cũng có đa hình khi Java chọn phiên bản `area()` theo hình được truyền vào.

**Thử ngay.** Thêm lớp `Triangle extends Shape` và tính diện tích theo công thức đáy × chiều cao ÷ 2. Dùng `printArea()` để in kết quả.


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
