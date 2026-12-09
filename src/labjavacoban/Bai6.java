package labjavacoban;

import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int day = scanner.nextInt();

        /*
        String dayName;

        switch (day){
            case 2:
                dayName = "Thu Hai";
                break;
            case 3:
                dayName = "Thu Ba";
                break;
            case 4:
                dayName = "Thu Tu";
                break;
            case 5:
                dayName = "Thu Nam";
                break;
            case 6:
                dayName = "Thu Sau";
                break;
            case 7:
                dayName = "Thu Bay";
                break;
            case 8:
                dayName = "Chu Nhat";
                break;
            default:
                dayName = "Ngay khong hop le";    
        }

        System.out.println(dayName);
        */
        tenNgay(day);
        scanner.close();
    }

    public static void tenNgay(int day){
        String dayName;

        switch (day){
            case 2:
                dayName = "Thu Hai";
                break;
            case 3:
                dayName = "Thu Ba";
                break;
            case 4:
                dayName = "Thu Tu";
                break;
            case 5:
                dayName = "Thu Nam";
                break;
            case 6:
                dayName = "Thu Sau";
                break;
            case 7:
                dayName = "Thu Bay";
                break;
            case 8:
                dayName = "Chu Nhat";
                break;
            default:
                dayName = "Ngay khong hop le";    
        }

        System.out.println(dayName);
    }
}
