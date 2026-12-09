package oop_abstraction;

import java.util.Locale;

public class MainOA {
    public static void main(String[] args) {
        printArea("Hình chữ nhật", new Rectangle(3, 4));
        printArea("Hình tròn", new Circle(2));
    }

    private static void printArea(String name, Shape shape) {
        // Hàm này chỉ cần biết Shape có phương thức area().
        System.out.printf(Locale.ROOT, "%s: %.2f%n", name, shape.area());
    }
}
