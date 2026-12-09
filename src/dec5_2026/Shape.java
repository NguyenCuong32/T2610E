package dec5_2026;

public abstract class Shape implements IShape {
    private String shapeName;

    public Shape(String shapeName) {
        this.shapeName = shapeName;
    }

    //dung method thi override
    @Override
    public String getShapeName() {
        return shapeName;
    }

    protected void validatePositive(double value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " phai lon hon 0.");
        }
    }

    public void printInfo() {
        System.out.printf("- %s -%n", getShapeName()); //%s = "getShapeName()"
        System.out.printf("Chu vi   : %.2f%n", calculatePerimeter());
        System.out.printf("Dien tich: %.2f%n", calculateArea());
    }
}