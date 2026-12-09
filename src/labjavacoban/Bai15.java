package labjavacoban;

import java.util.Scanner;
//Nhập số nguyên n từ 2 đến 1.000.000. 
// In các thừa số nguyên tố của n theo thứ tự tăng dần. 
// Mỗi thừa số xuất hiện đúng số lần tương ứng với số mũ của nó. 
// In trên một dòng, dùng một dấu cách giữa hai số.

/**
 * Lớp biểu diễn bài toán phân tích thừa số nguyên tố theo hướng OOP đơn giản.
 */
class PrimeFactorizer {
    private final int number;

    public PrimeFactorizer(int number) {
        this.number = number;
    }

    /**
     * In các thừa số nguyên tố của number theo thứ tự tăng dần trên một dòng,
     * cách nhau bởi đúng một dấu cách. Không dùng mảng hay danh sách.
     */
    public void printFactors() {
        int current = number;
        boolean isFirst = true;

        // Chia hết cho 2 trước để xử lý toàn bộ số mũ của thừa số 2
        while (current % 2 == 0) {
            if (!isFirst) {
                System.out.print(" ");
            }
            System.out.print(2);
            isFirst = false;
            current /= 2;
        }

        // Duyệt các số lẻ từ 3 đến căn bậc hai của current
        for (int i = 3; (long) i * i <= current; i += 2) {
            while (current % i == 0) {
                if (!isFirst) {
                    System.out.print(" ");
                }
                System.out.print(i);
                isFirst = false;
                current /= i;
            }
        }

        // Nếu phần còn lại lớn hơn 1 thì đó là thừa số nguyên tố cuối cùng
        if (current > 1) {
            if (!isFirst) {
                System.out.print(" ");
            }
            System.out.print(current);
        }

        System.out.println();
    }
}

public class Bai15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        PrimeFactorizer factorizer = new PrimeFactorizer(n);
        factorizer.printFactors();
    }


}

