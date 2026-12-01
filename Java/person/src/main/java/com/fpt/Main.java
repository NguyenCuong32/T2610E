package com.fpt;

public class Main {
    public static void main(String[] args) {
        System.out.println("Thong tin lop T2610E!");

        // Tạo một đối tượng Person
        Person linhnm = new Person();
        linhnm.setName("Nguyen My Linh");
        linhnm.setAge(20);
        linhnm.setHeight(1.65);
        linhnm.setWeight(50.0); 
        linhnm.eat();
        linhnm.sleep();
        linhnm.walk();

        Person thuqt = new Person();
        thuqt.setName("Quynh Thu");
        thuqt.setAge(19);
        thuqt.setHeight(1.60);
        thuqt.setWeight(45.0);
        thuqt.eat();
        thuqt.sleep();
        thuqt.walk();

    }
}