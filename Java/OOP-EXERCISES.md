# Bài tập và trắc nghiệm OOP trong Java

Đọc [tài liệu minh họa bốn tính chất OOP](OOP-README.md) và chạy các demo tương ứng trước khi làm bài.

## Bài tập thực hành

### 1. Đóng gói — Chuyển tiền giữa hai tài khoản

Mở rộng `BankAccount` trong `oop-encapsulation` với phương thức `transferTo(BankAccount target, long amount)`. Giữ `balance` là `private`. Kiểm tra tài khoản nhận, số tiền dương, số dư nguồn và giới hạn `long` của tài khoản nhận trước khi cập nhật. Từ chối chuyển vào chính tài khoản nguồn. Nếu giao dịch bị từ chối, số dư của cả hai tài khoản phải giữ nguyên.

| Tình huống | Kết quả mong đợi |
| --- | --- |
| A có 500.000 đồng, B có 100.000 đồng. A chuyển cho B 150.000 đồng. | A còn 350.000 đồng, B có 250.000 đồng. |
| Từ trạng thái trên, A chuyển tiếp 400.000 đồng. | Giao dịch bị từ chối. Số dư của A và B lần lượt vẫn là 350.000 và 250.000 đồng. |
| A chuyển cho chính A, chuyển 0 đồng hoặc chuyển tới `null`. | Giao dịch bị từ chối và số dư giữ nguyên. |
| B đang có `Long.MAX_VALUE` đồng. A chuyển cho B 1 đồng. | Giao dịch bị từ chối và số dư hai tài khoản giữ nguyên. |

### 2. Kế thừa — Thêm lớp giảng viên

Trong `oop-inheritance`, tạo `Teacher extends Person` với trường `private final String subject`. Hàm tạo gọi `super(name)`. Viết phương thức `teach()` để in môn học của giảng viên. Trong `Main`, tạo một `Student` và một `Teacher`, gọi `introduce()` cho cả hai rồi gọi hành vi riêng của từng đối tượng.

**Kiểm tra.** Giảng viên tên An, dạy Java, phải tự giới thiệu tên An và in môn Java. Tìm lớp đang định nghĩa phương thức `introduce()` mà cả hai đối tượng đều gọi được.

### 3. Đa hình — Bổ sung tiếng kêu

Trong `oop-polymorphism`, tạo `Duck extends Animal` và ghi đè `makeSound()` để in `Vịt kêu cạp cạp!`. Thêm một `Duck` vào mảng `Animal[]`. Giữ nguyên vòng lặp gọi `animal.makeSound()`.

**Kiểm tra.** Mảng chứa chó, mèo và vịt theo thứ tự đó. Khi đổi thứ tự phần tử, thứ tự tiếng kêu cũng phải đổi theo. Giải thích Java dựa vào thông tin nào để chọn phương thức ở mỗi lượt.

### 4. Trừu tượng — Tính tổng diện tích

Trong `oop-abstraction`, tạo `Triangle extends Shape` với đáy và chiều cao. Triển khai `area()` theo công thức đáy × chiều cao ÷ 2. Viết hàm `totalArea(Shape[] shapes)` cộng diện tích bằng cách gọi `area()` trên từng phần tử.

**Kiểm tra.** Hình chữ nhật 3 × 4 có diện tích 12, tam giác đáy 6 và chiều cao 4 có diện tích 12, hình tròn bán kính 2 có diện tích khoảng 12,57. Khi in tổng với hai chữ số thập phân, kết quả là `36.57` nếu dùng `Locale.ROOT`.

### 5. Tổng hợp — Tính lương nhân viên

Tạo lớp trừu tượng `Employee` với tên lưu trong trường `private final`, phương thức `getName()` và phương thức trừu tượng `long calculatePay()`. Tạo hai lớp con `SalariedEmployee` trả về lương cố định và `HourlyEmployee` tính lương bằng số giờ × đơn giá. Hai lớp con gọi `super(name)` trong hàm tạo và kiểm tra các khoản tiền hoặc số giờ âm.

Trong `Main`, đưa cả hai loại nhân viên vào một mảng `Employee[]`. Duyệt mảng một lần để in tên, lương từng người và tổng quỹ lương. Ghi chú một vị trí trong mã minh họa mỗi tính chất OOP.

**Kiểm tra.** Lan có lương cố định 8.000.000 đồng. Minh làm 40 giờ với đơn giá 100.000 đồng/giờ. Tổng quỹ lương phải là 12.000.000 đồng.

## Trắc nghiệm

Mỗi câu có một đáp án đúng.

### Đóng gói

1. Nếu `balance` được khai báo `private` trong `BankAccount`, thao tác nào hợp lệ từ lớp `Main`?
   - A. Gán `account.balance = 100`.
   - B. Đọc `account.getBalance()`.
   - C. Tăng `account.balance++`.
   - D. Đọc trực tiếp `account.balance` nếu hai lớp cùng package.
2. Tài khoản có 350.000 đồng. Demo gọi `withdraw(400_000)` và bắt ngoại lệ. Số dư sau đó là bao nhiêu?
   - A. −50.000 đồng
   - B. 0 đồng
   - C. 350.000 đồng
   - D. 400.000 đồng
3. Thiết kế nào giúp duy trì điều kiện số dư luôn không âm?
   - A. Khai báo số dư là `public`.
   - B. Thêm setter chấp nhận mọi số nguyên.
   - C. Chỉ kiểm tra số tiền khi in số dư.
   - D. Giữ số dư là `private` và kiểm tra điều kiện trước mỗi lần thay đổi.

### Kế thừa

4. Dòng nào khai báo `Student` là lớp con của `Person`?
   - A. `class Student extends Person`
   - B. `class Student implements Person`
   - C. `class Person extends Student`
   - D. `class Student super Person`
5. Trong hàm tạo `Student`, `super(name)` gọi thành phần nào?
   - A. Phương thức `Student.study()`
   - B. Phương thức `Person.introduce()`
   - C. Hàm tạo `Person` nhận tham số tên
   - D. Hàm tạo hiện tại của `Student`
6. Trong demo hiện tại, vì sao `student.introduce()` biên dịch được?
   - A. Java tự sinh `introduce()` cho mọi lớp có hàm tạo.
   - B. `Student` kế thừa phương thức `public introduce()` từ `Person`.
   - C. `super(name)` tự tạo một phiên bản `introduce()` trong `Student`.
   - D. Hai lớp cùng package nên mọi phương thức đều gọi được qua đối tượng `Student`.

### Đa hình

7. Trong demo, đoạn `Animal animal = new Cat(); animal.makeSound();` chạy phiên bản nào?
   - A. `Animal.makeSound()`
   - B. `Dog.makeSound()`
   - C. Cả `Animal.makeSound()` và `Cat.makeSound()`
   - D. `Cat.makeSound()`
8. Nếu `Cat` viết nhầm thành `makeSound(int volume)` nhưng vẫn giữ `@Override`, chuyện gì xảy ra?
   - A. Trình biên dịch báo lỗi.
   - B. Java tự điền `volume = 0`.
   - C. Đoạn mã chỉ lỗi khi chạy.
   - D. Java tự bỏ tham số để ghi đè phương thức lớp cha.
9. Đoạn `Animal[] animals = {new Dog(), new Cat(), new Dog()};` in tiếng kêu theo thứ tự nào khi duyệt từ đầu mảng?
   - A. Meo meo, gâu gâu, meo meo
   - B. Gâu gâu, gâu gâu, meo meo
   - C. Gâu gâu, meo meo, gâu gâu
   - D. Ba lần tiếng kêu chung của `Animal`

### Trừu tượng

10. Vì sao `new Shape()` trong demo gây lỗi biên dịch?
    - A. Java yêu cầu bán kính trước khi tạo một `Shape`.
    - B. `Shape` là lớp trừu tượng nên không thể tạo đối tượng trực tiếp.
    - C. `Shape` chỉ được dùng làm kiểu trả về.
    - D. Mọi lớp chứa `double` đều cần tham số hàm tạo.
11. Lớp cụ thể `Triangle extends Shape` trong bài tập cần làm gì để biên dịch?
    - A. Khai báo thêm trường `area` kiểu `double`.
    - B. Viết phương thức có chữ ký `double area(double base)`.
    - C. Khai báo lại `area()` là `abstract`.
    - D. Triển khai `public double area()`.
12. Hàm `printArea(String name, Shape shape)` có thể dùng cho `Triangle` sau khi lớp này triển khai `area()`. Vì sao?
    - A. `Triangle` là một `Shape` và cung cấp hành vi `area()` mà hàm cần.
    - B. `printArea()` tự suy ra công thức từ tên hình.
    - C. Mọi đối tượng Java đều có phương thức `area()`.
    - D. `Triangle` có cùng công thức với `Rectangle`.

## Đáp án và giải thích

| Câu | Đáp án | Giải thích |
| --- | --- | --- |
| 1 | B | `getBalance()` là phương thức công khai mà lớp `Main` có thể gọi. |
| 2 | C | Giao dịch bị từ chối trước khi phép trừ xảy ra. |
| 3 | D | Trường riêng và các thao tác có kiểm tra giúp lớp giữ số dư hợp lệ. |
| 4 | A | Từ khóa `extends` đứng giữa tên lớp con và tên lớp cha. |
| 5 | C | `super(name)` gọi hàm tạo của lớp cha với tham số `name`. |
| 6 | B | `Student` kế thừa được phương thức công khai `introduce()` từ `Person`. |
| 7 | D | Đối tượng thực tế là `Cat`, nên Java chạy phương thức ghi đè của `Cat`. |
| 8 | A | `makeSound(int)` có chữ ký khác `makeSound()`, nên `@Override` khiến trình biên dịch phát hiện lỗi. |
| 9 | C | Vòng lặp lần lượt xử lý đối tượng `Dog`, `Cat` rồi `Dog`. |
| 10 | B | Có thể khai báo biến kiểu `Shape` và gán cho nó một đối tượng thuộc lớp con cụ thể. |
| 11 | D | Lớp con cụ thể phải triển khai phương thức trừu tượng với chữ ký và quyền truy cập tương thích. |
| 12 | A | Tham số kiểu `Shape` chấp nhận `Triangle` và cho phép gọi `area()` qua kiểu chung. |
