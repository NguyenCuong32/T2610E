package labjavacoban;

//Nhập hai số nguyên a và b thỏa mãn 0 ≤ a ≤ b ≤ 100.000. Viết hàm kiểm tra một số có đọc giống nhau từ trái sang phải và từ phải sang trái hay không. In các số đối xứng trong đoạn từ a đến b, kể cả hai đầu mút, theo thứ tự tăng dần trên một dòng. Dùng một dấu cách giữa hai số. Nếu không có kết quả, in KHONG CO.
import java.util.Scanner;

/**
 * Lớp biểu diễn bài toán tìm các số đối xứng (palindrome) trong đoạn [a, b].
 */
class PalindromeNumberFinder {
    private final int start;
    private final int end;

    public PalindromeNumberFinder(int start, int end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Hàm boolean kiểm tra một số nguyên không âm có đọc giống nhau
     * từ trái sang phải và từ phải sang trái hay không.
     */
    public static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }

        int original = number;
        int reversed = 0;

        // Đảo ngược chữ số của number bằng vòng lặp
        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }

    /**
     * Duyệt từ start đến end và in các số đối xứng trên một dòng,
     * cách nhau bởi đúng một dấu cách. Nếu không có thì in "KHONG CO".
     */
    public void printPalindromes() {
        boolean found = false;

        for (int current = start; current <= end; current++) {
            if (isPalindrome(current)) {
                if (found) {
                    System.out.print(" ");
                }
                System.out.print(current);
                found = true;
            }
        }

        if (!found) {
            System.out.println("KHONG CO");
        } else {
            System.out.println();
        }
    }
}

public class Bai19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        scanner.close();

        PalindromeNumberFinder finder = new PalindromeNumberFinder(a, b);
        finder.printPalindromes();
    }
}