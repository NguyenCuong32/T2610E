package labjavaoop;
/*
Dễ · Đóng gói
Viết lớp Wallet có số dư private kiểu int, bắt đầu từ 0. Cài getBalance(), topUp(int amount) và pay(int amount). Hai phương thức giao dịch trả boolean. Chỉ nhận số tiền dương. Từ chối nạp nếu số dư sẽ vượt 500.000 đồng và từ chối thanh toán nếu thiếu tiền. Giao dịch thất bại giữ nguyên số dư.
Ca kiểm thử  Nạp 200.000 → true. Chi 80.000 → true. Chi 150.000 → false. Nạp 0 → false. Nạp 400.000 → false. Số dư cuối là 120.000.
Gợi ý  Dùng điều kiện amount > 500_000 - balance để kiểm tra hạn mức nạp.

*/
public class Bai1 {

    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        System.out.println(wallet.topUp(200000));
        System.out.println(wallet.pay(80000));
        System.out.println(wallet.pay(150000));
        System.out.println(wallet.topUp(0));
        System.out.println(wallet.topUp(400000));
        System.out.println(wallet.getBalance());
    }   

}

class Wallet{
    private static int balance = 0;
    private static final int maxBalance = 500000;

    public int getBalance() {
        return balance;
    }

    public boolean topUp(int amount){
        if (amount <= 0 || amount > maxBalance - balance) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean pay(int amount){
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

}