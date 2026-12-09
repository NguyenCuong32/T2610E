package labjavacoban;

import java.util.Scanner;

public class Bai10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        scanner.close();
        if(n<2){
            System.out.println("Khong co so nguyen to");
            return;
        }

        for(int number = 2; number <= n; number++){
            if(isPrime(number)){
                System.out.println(number);
            }
        }

        
    }

    public static boolean isPrime(int number){
        if(number < 2){
            return false;
        }
        for(int divisor = 2; divisor * divisor <= number; divisor++){
            if(number%divisor==0){
                return false;
            }
        }
        return true;
    }

}

