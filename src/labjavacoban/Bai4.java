package labjavacoban;

import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
  
        scanner.close();
        numChanLe(number);
    }
    public static void numChanLe(int number){
        if(number % 2 ==0){
            System.out.println("So chan");
        } else {
            System.out.println("So le");
        }
    }
    
}
