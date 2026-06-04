package Practice;

public class Square extends Shape {
    private int side;

    Square(int side) {
        this.side = side;
    }

    public void calculateArea() {
        System.out.println("THE AREA IS SQUARE IS " + side * side);
    }

}
