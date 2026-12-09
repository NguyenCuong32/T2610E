package labjavaoop;
/*
Vừa · Đa hình
Viết Ticket với price() trả 0 làm giá mặc định. Tạo AdultTicket, ChildTicket và StudentTicket kế thừa Ticket. Ghi đè price() với mức giá lần lượt 80.000, 50.000 và 60.000 đồng. Đưa các vé vào Ticket[] và dùng một vòng lặp gọi price() để in từng giá và tổng.
Ca kiểm thử  Với một vé mỗi loại, in lần lượt 80000, 50000, 60000 và tổng 190000.
Gợi ý  Khai báo biến vòng lặp kiểu Ticket. Để từng lớp con quyết định giá qua price().

*/

class Ticket {
    public long price() {
        return 0L;
    }
}

class AdultTicket extends Ticket {
    @Override
    public long price() {
        return 80_000L;
    }
}

class ChildTicket extends Ticket {
    @Override
    public long price() {
        return 50_000L;
    }
}

class StudentTicket extends Ticket {
    @Override
    public long price() {
        return 60_000L;
    }
}

public class Bai6 {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new AdultTicket(),
            new ChildTicket(),
            new StudentTicket()
        };

        long total = 0L;
        for (Ticket ticket : tickets) {
            long ticketPrice = ticket.price();
            System.out.println(ticketPrice);
            total += ticketPrice;
        }

        System.out.println("Tong: " + total);
    }
    
}
