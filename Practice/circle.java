package Practice;

public class circle extends Shape {
    public int radius;

    circle(int radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        System.out.println("THE AREA OF CIRCLE IS " + Math.PI * Math.pow(radius, 2));
    }
}
