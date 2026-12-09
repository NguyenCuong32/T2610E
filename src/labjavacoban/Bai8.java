package labjavacoban;

import java.util.Scanner;

public class Bai8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int number = scanner.nextInt();
        

        System.out.println("So chu so: "+ digitCount(number));

        scanner.close();
    }
    public static int digitCount(int number){
        int digitCount = 1;

        while (number <= -10 || number >= 10){
            number /= 10;
            digitCount ++;
        }
        return digitCount;
    }
}
