package labjavacoban;

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int totalSeconds = scanner.nextInt();

        System.out.printf("%d gio %d phut %d giay%n", timGio(totalSeconds), timPhut(totalSeconds), timGiay(totalSeconds));
        scanner.close();
    }
    public static int timGio(int totalSeconds){
        int hours = totalSeconds / 3600;
        return hours;
    }
    public static int timPhut(int totalSeconds){
        int minutes = totalSeconds % 3600 /60;
        return minutes;
    }
    public static int timGiay(int totalSeconds){
        int seconds = totalSeconds % 60;
        return seconds;
    }
    
}
