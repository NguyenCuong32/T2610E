package dec5_2026;

public class Circle extends Shape implements ICircle {
    private double radius;

    public Circle(double radius) {
        super("Hinh tron");
        setRadius(radius);
    }

    @Override
    public double getRadius() {
        return radius;
    }

    @Override
    public void setRadius(double radius) {
        validatePositive(radius, "Ban kinh");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}
