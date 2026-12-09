package labjavacoban;

import java.util.Locale;
import java.util.Scanner; 


public class Bai2 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double length = scanner.nextDouble();
        double width = scanner.nextDouble();

        //phai nhap chieu dai 5.5 va chieu rong 3.2 tai Terminal (chieu dai Enter chieu rong Enter)
        System.out.printf(Locale.US, "Chu vi: %.2f%n", chuvi(length,width));
        System.out.printf(Locale.US, "Dien tich: %.2f%n", dientich(length,width));

        scanner.close();
    }
    public static double chuvi(double length, double width){
        double perimeter = (length + width) * 2;
        return perimeter;

    }
    public static double dientich(double length, double width){
        double area = length * width;
        return area;
    }
}
