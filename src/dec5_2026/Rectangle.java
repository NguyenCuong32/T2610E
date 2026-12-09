package dec5_2026;

public class Rectangle extends Shape implements IRectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Hinh chu nhat");
        setWidth(width);
        setHeight(height);
    }

    @Override
    public double getWidth() {
        return width;
    }

    @Override
    public double getHeight() {
        return height;
    }

    @Override
    public void setWidth(double width) {
        validatePositive(width, "Chieu rong");
        this.width = width;
    }

    @Override
    public void setHeight(double height) {
        validatePositive(height, "Chieu cao");
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }
}
