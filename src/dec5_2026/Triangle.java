package dec5_2026;

public class Triangle extends Shape implements ITriangle {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        super("Hinh tam giac");
        setSides(sideA, sideB, sideC);
    }

    @Override
    public double getSideA() {
        return sideA;
    }

    @Override
    public double getSideB() {
        return sideB;
    }

    @Override
    public double getSideC() {
        return sideC;
    }

    @Override
    public void setSides(double sideA, double sideB, double sideC) {
        validatePositive(sideA, "Canh A");
        validatePositive(sideB, "Canh B");
        validatePositive(sideC, "Canh C");

        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new IllegalArgumentException("Tong hai canh bat ky phai lon hon canh con laui.");
        }

        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public double calculateArea() {
        // Công thức Heron
        double semiPerimeter = calculatePerimeter() / 2.0;
        return Math.sqrt(
            semiPerimeter
                * (semiPerimeter - sideA)
                * (semiPerimeter - sideB)
                * (semiPerimeter - sideC)
        );
    }
}
