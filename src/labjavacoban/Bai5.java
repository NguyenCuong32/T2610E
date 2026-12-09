package labjavacoban;

import java.util.Locale;
import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double score = scanner.nextDouble();

        diem(score);
        scanner.close();
    }
    public static void diem(double score){
        if(score < 0 || score > 10){
            System.out.println("Diem khong hop le");
        }   
        else if(score>=8){
            System.out.println("Gioi");
        }
        else if(score >= 6.5){
            System.out.println("Kha");
        }
        else if(score >= 5){
            System.out.println("Trung binh");
        }
        else{
            System.out.println("Yeu");
        }
    }
}
