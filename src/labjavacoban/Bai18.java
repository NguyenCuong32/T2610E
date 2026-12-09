package labjavacoban;
//Nhập số dư ban đầu từ 0 đến 1.000.000.000 đồng, sau đó nhập số lượt rút n từ 1 đến 100. Nhập n số tiền rút nguyên, mỗi số có độ lớn tối đa 1.000.000.000. Mỗi lượt chỉ thành công nếu số tiền dương, là bội số của 50.000 và không vượt quá số dư hiện tại. In OK hoặc TU CHOI cho từng lượt. Chỉ trừ tiền khi lượt rút thành công. Dòng cuối in số dư còn lại.

import java.util.Scanner;

/**
 * Lớp biểu diễn tài khoản ATM và xử lý các lượt rút tiền.
 */
class AtmAccount {
    private static final long DENOMINATION = 50_000L;
    private long balance;

    public AtmAccount(long initialBalance) {
        this.balance = initialBalance;
    }

    public long getBalance() {
        return balance;
    }

    /**
     * Xử lý một lượt rút tiền và cập nhật số dư nếu hợp lệ.
     * Trả về true nếu rút thành công, ngược lại trả về false.
     */
    public boolean withdraw(long amount) {
        if (amount > 0 && amount % DENOMINATION == 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

public class Bai18 {
    // Thực hiện xử lý một lượt rút và in kết quả theo yêu cầu đề bài
    private static void processWithdrawal(AtmAccount account, long amount) {
        if (account.withdraw(amount)) {
            System.out.println("OK");
        } else {
            System.out.println("TU CHOI");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long initialBalance = scanner.nextLong();
        int n = scanner.nextInt();

        AtmAccount account = new AtmAccount(initialBalance);

        // Vòng lặp xử lý lần lượt n lượt rút tiền
        for (int i = 0; i < n; i++) {
            long amount = scanner.nextLong();
            processWithdrawal(account, amount);
        }

        scanner.close();

        // Dòng cuối in số dư còn lại
        System.out.println(account.getBalance());
    }
}