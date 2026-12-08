package com.fpt;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo Abstraction");
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println("Area of rectangle: " + rectangle.area());
        System.out.println("Perimeter of rectangle: " + rectangle.perimeter());
        Square square = new Square(5);
        System.out.println("Area of square: " + square.area());
        System.out.println("Perimeter of square: " + square.perimeter());
    }
}