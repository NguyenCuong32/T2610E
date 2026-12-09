package dec5_2026;

public interface ITriangle extends IShape {
    double getSideA();
    double getSideB();
    double getSideC();
    void setSides(double sideA, double sideB, double sideC);
}