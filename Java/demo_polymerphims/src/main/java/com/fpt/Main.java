package com.fpt;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo Polymorphism");
        PrintController canon = new CanonMachine();
        PrintController lg = new LGMachine();
        canon.print();
        lg.print();
    }
}