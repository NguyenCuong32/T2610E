package labjavacoban;
/*
Nhập số nguyên n từ 0 đến 1.000.000. 
Viết hàm trả về biểu diễn nhị phân của n dưới dạng String. 
In kết quả trên một dòng, bỏ các chữ số 0 ở đầu. 
Riêng n bằng 0 thì in 0. Thực hiện bằng phép toán và vòng lặp.
*/

import java.util.Scanner;

public class Bai14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            if (n >= 0 && n <= 1000000) {
                System.out.println(toBinary(n));
            }
        }
        scanner.close();
    }

    public static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }

        StringBuilder binary = new StringBuilder();
        while (n > 0) {
            int remainder = n % 2;
            binary.append(remainder);
            n /= 2;
        }

        return binary.reverse().toString();
    }

}
