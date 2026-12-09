package labjavacoban;

import java.util.Scanner;

public class Bai9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();

        int maximum = findMax(first, second, third);
        System.out.println("So lon nhat: " + maximum);

        scanner.close();
    }

    public static int findMax(int first, int second, int third){
        int maximum = first;
        if(second > maximum){
            maximum = second;
        }
        if(third > maximum){
            maximum = third;
        }
        return maximum;
    }

}
