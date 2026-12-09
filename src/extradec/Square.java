package extradec;

public class Square implements ISquare{
    
    public double calArea(double sideLength) {
        double squareArea = sideLength*sideLength;
        return squareArea;
        
    }
    public double calPerimeter(double sideLength){
        double squarePerimeter = (sideLength+sideLength)*2;
        return squarePerimeter;
    }
}
