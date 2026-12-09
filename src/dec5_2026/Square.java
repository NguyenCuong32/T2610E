package dec5_2026;

public class Square extends Shape implements ISquare {
    private double side;

    public Square(double side) {
        super("Hinh vuong");
        setSide(side);
    }

    @Override
    public double getSide() {
        return side;
    }

    @Override
    public void setSide(double side) {
        validatePositive(side, "Canh hinh vuong");
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }
}
