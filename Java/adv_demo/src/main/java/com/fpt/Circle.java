package com.fpt;

public class Circle implements IShape, ICircle {
    private double radius;
/// Bộ khởi tạo mặc định
    public Circle() {
    }
/// Bộ khởi tạo có tham số để khởi tạo bán kính của hình tròn
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 4 * Math.PI * radius;
    }
    @Override
    public double getRadius() {
        return radius;
    }
  

}
