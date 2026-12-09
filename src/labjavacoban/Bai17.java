package labjavacoban;


//Nhập ngày, tháng và năm theo thứ tự, mỗi giá trị là một số nguyên. Năm nhập từ 1900 đến 2099. Năm nhuận chia hết cho 400 hoặc chia hết cho 4 nhưng không chia hết cho 100. Tháng 2 có 28 hoặc 29 ngày tùy năm. Tháng 4, 6, 9, 11 có 30 ngày, các tháng còn lại có 31 ngày. In ngày kế tiếp theo dạng dd/MM/yyyy. Nếu ngày nhập không hợp lệ, in INVALID.

import java.util.Scanner;

/**
 * Lớp biểu diễn một ngày dương lịch và tính ngày kế tiếp.
 */
class CalendarDate {
    private final int day;
    private final int month;
    private final int year;

    public CalendarDate(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Kiểm tra năm nhuận theo quy tắc lịch Gregory
    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Trả về số ngày tối đa của một tháng trong một năm nhất định bằng switch
    public static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return 0;
        }
    }

    // Kiểm tra ngày, tháng, năm có hợp lệ không
    public boolean isValid() {
        if (year < 1900 || year > 2099) {
            return false;
        }
        if (month < 1 || month > 12) {
            return false;
        }
        int maxDay = getDaysInMonth(month, year);
        return day >= 1 && day <= maxDay;
    }

    // Tính và trả về đối tượng CalendarDate của ngày kế tiếp
    public CalendarDate nextDate() {
        int maxDay = getDaysInMonth(month, year);

        if (day < maxDay) {
            return new CalendarDate(day + 1, month, year);
        }
        if (month < 12) {
            return new CalendarDate(1, month + 1, year);
        }
        return new CalendarDate(1, 1, year + 1);
    }

    // Định dạng ngày theo chuẩn dd/MM/yyyy
    public String formatDdMmYyyy() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}

public class Bai17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();
        scanner.close();

        CalendarDate date = new CalendarDate(day, month, year);
        if (!date.isValid()) {
            System.out.println("INVALID");
        } else {
            System.out.println(date.nextDate().formatDdMmYyyy());
        }
    }
}