package labjavacoban;
/*
Nhập một số nguyên kiểu int. 
Đếm các chữ số chẵn và lẻ, bỏ qua dấu âm. 
Chữ số 0 là chữ số chẵn và số 0 có một chữ số. 
In số chữ số chẵn trước, rồi đến số chữ số lẻ, mỗi kết quả trên một dòng.
*/
import java.util.Scanner;

public class Bai13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //

        int n = scanner.nextInt();
        
        int evenCount = 0; //biến đếm số chữ số chẵn
        int oddCount = 0; //biến đếm số chữ số lẻ
        // Trường hợp đặc biệt: số 0 có 1 chữ số chẵn
        if (n == 0) {
            evenCount = 1;
        } else {
            // Dùng long để tránh tràn số khi n = Integer.MIN_VALUE (-2147483648)
            long value = Math.abs((long) n);

            while (value > 0) {
                int digit = (int) (value % 10);
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                value /= 10;
            }
        }

        scanner.close();
        // In số chữ số chẵn trước, rồi đến số chữ số lẻ, mỗi kết quả trên một dòng
        System.out.println(evenCount);
        System.out.println(oddCount);
    }

}
