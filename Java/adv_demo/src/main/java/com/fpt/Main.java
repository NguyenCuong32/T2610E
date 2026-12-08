package com.fpt;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo github");
        System.out.println("Bai tap 1: Tinh dien tich va chu vi hinh vuong");
        Square square = new Square(5);
        System.out.println("Dien tich hinh vuong: " + square.area());
        System.out.println("Chu vi hinh vuong: " + square.perimeter());

        Circle circle = new Circle(3);
        System.out.println("Bai tap 2: Tinh dien tich va chu vi hinh tron");
        System.out.println("Dien tich hinh tron: " + circle.area());
        System.out.println("Chu vi hinh tron: " + circle.perimeter());

        BankAccount account = new BankAccount();
        account.deposit(500);
        account.getBalance();
    }
}