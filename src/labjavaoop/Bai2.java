package labjavaoop;

/*
Dễ · Đóng gói
Tạo StudentGrade với name kiểu String và score kiểu int, cả hai đều là private. Constructor nhận tên, điểm khởi tạo bằng 0. Viết updateScore(int value) trả boolean và chỉ chấp nhận 0–100. Viết getScore() và isPassed(), với mức đạt từ 50 điểm.
Ca kiểm thử  Cập nhật 49 → true, chưa đạt. Cập nhật 50 → true, đạt. Cập nhật 105 → false, điểm vẫn là 50.
Gợi ý  Đặt điều kiện kiểm tra đầu vào trước câu lệnh gán score.

*/
public class Bai2 {
    public static void main(String[] args) {
        StudentGrade sg = new StudentGrade("Nam");

        System.out.println(sg.updateScore(49));  // true (cập nhật 49)
        System.out.println(sg.updateScore(50));  // true (cập nhật 50)
        System.out.println(sg.updateScore(150)); // false (ngoài 0-100, giữ nguyên 50)
        System.out.println(sg.getScore());       // 50
        System.out.println(sg.isPassed());       // true
    }
}

class StudentGrade {
    private String name;
    private int score;

    public StudentGrade(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public void updateName(String name) {
        this.name = name;
    }

    public boolean updateScore(int value) {
        if (value < 0 || value > 100) {
            return false;
        }
        this.score = value;
        return true;
    }

    public int getScore() {
        return score;
    }

    public boolean isPassed() {
        return score >= 50;
    }
}