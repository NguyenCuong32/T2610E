package extradec;

public class MainSquare extends Square{

    public static void main(String[] args) {
        System.out.println("Tinh dien tich, chu vi cac hinh:");
        Square square = new Square();
        double sideLength=6.0;
        double squareArea = square.calArea(sideLength);
        double squarePerimeter=square.calPerimeter(sideLength);
        System.out.println("Hinh vuong: Dien tich = "+squareArea+" , Chu vi: "+squarePerimeter);
    }
}
