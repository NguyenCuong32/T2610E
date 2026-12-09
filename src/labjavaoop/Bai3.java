package labjavaoop;

/*
Dễ · Đóng gói
Viết Book với title và borrowed ở private. Lúc mới tạo, sách có thể cho mượn. borrow() chỉ thành công khi sách đang có sẵn. returnBook() chỉ thành công khi sách đang được mượn. Mỗi thao tác trả boolean. Thêm isBorrowed() để đọc trạng thái.
Ca kiểm thử  Gọi borrow(), borrow(), returnBook(), returnBook() lần lượt cho true, false, true, false. Trạng thái cuối là false.
Gợi ý  Biểu diễn trạng thái bằng boolean và chỉ đổi trạng thái khi thao tác hợp lệ.

*/

public class Bai3 {

    public static void main(String[] args) {
        Book book = new Book("Book 1");

        // System.out.println("Ban dau sach dang muon? " + book.isBorrowed()); // false
        System.out.println(book.borrow()); // true (muon sach)
        // System.out.println("Đang muon? " + book.isBorrowed()); // true
        System.out.println(book.borrow()); // false (sach dang muon khong the muon lai)
        System.out.println(book.returnBook()); // true (tra sach)
        System.out.println(book.returnBook()); // false (sach da tra khong the tra lai)

    }

}

//
class Book {
    private final String title;
    private boolean borrowed;

    public Book(String title) {
        this.title = title;
        this.borrowed = false; // Sach moi tao chua duoc muon
    }

    public String getTitle() {
        return title;
    }

    // sach dang muon
    public boolean isBorrowed() {
        return borrowed;
    }

    public boolean borrow() {
        if (borrowed) {
            return false; // da muon thi false do khong co sach de muon
        } else {
            borrowed = true; //nguoc lai thi cho muon
            return true;
        }

    }

    public boolean returnBook() {
        if (borrowed) {
            borrowed = false; // da muon thi tra sach, borrow doi thanh false
            return true; //cho phep tra sach thi true
        } else {
            return false;
        }
    }

}