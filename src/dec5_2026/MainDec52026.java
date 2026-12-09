package dec5_2026;

public class MainDec52026 {
    public static void main(String[] args) {

        Square square = new Square(5);
        Rectangle rectangle = new Rectangle(4, 7);
        Triangle triangle = new Triangle(3, 4, 5);
        Circle circle = new Circle(3);

        square.printInfo();
        System.out.println(); // khoang cach thong tin hien thi

        rectangle.printInfo();
        System.out.println(); //khoang cach thong tin hien thi

        triangle.printInfo();
        System.out.println(); //khoang cach thong tin hien thi

        circle.printInfo();
        System.out.println(); //khoang cach thong tin hien thi

    }
}