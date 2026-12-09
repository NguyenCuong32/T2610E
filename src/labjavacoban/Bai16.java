package labjavacoban;

//Nhập lần lượt các điểm nguyên. Số -1 kết thúc việc nhập và không được đưa vào thống kê. Mỗi bộ dữ liệu có tối đa 1.000 giá trị trước -1. Chỉ thống kê điểm từ 0 đến 10. In số điểm hợp lệ, điểm lớn nhất và điểm trung bình theo thứ tự đó, mỗi kết quả trên một dòng. Điểm trung bình có hai chữ số sau dấu chấm. Nếu không có điểm hợp lệ, chỉ in KHONG CO DIEM.


import java.util.Locale;
import java.util.Scanner;

public class Bai16 {
    private static int validCount = 0;
    private static int maxScore = Integer.MIN_VALUE;
    private static int sumScore = 0;

    // Kiểm tra và cập nhật thống kê nếu điểm nằm trong đoạn [0, 10]
    private static void processScore(int score) {
        if (score >= 0 && score <= 10) {
            validCount++;
            sumScore += score;
            if (score > maxScore) {
                maxScore = score;
            }
        }
    }

    // In kết quả theo đúng định dạng yêu cầu của đề bài
    private static void printResult() {
        if (validCount == 0) {
            System.out.println("KHONG CO DIEM");
            return;
        }

        double average = (double) sumScore / validCount;
        System.out.println(validCount);
        System.out.println(maxScore);
        System.out.printf(Locale.US, "%.2f%n", average);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            int score = scanner.nextInt();
            if (score == -1) {
                break;
            }
            processScore(score);
        }

        scanner.close();
        printResult();
    }
}