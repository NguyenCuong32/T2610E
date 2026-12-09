package labjavacoban;

import java.util.Scanner;

public class Bai7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();
        
        System.out.println("Tong: " +sumNumber(n));
        scanner.close();
    }
    public static long sumNumber(int n){
        long sum = 0;
        for (int number = 1; number <= n; number++){
            sum += number;
        }

        return sum;
    }
}
