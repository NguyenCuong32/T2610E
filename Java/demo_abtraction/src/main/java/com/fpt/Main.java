package com.fpt;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tinh dien tich cac hinh hoc");
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Square(5));
        shapes.add(new Rectangle(4, 6));

        for (int i = 0; i < shapes.size(); i++) {
            System.out.println("Dien tich hinh " + (i + 1) + " la: " + shapes.get(i).area());
        }

    }
}