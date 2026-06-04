public class Car {

    public String make;

    public String model;

    public int year;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public void displayDetails() {
        System.out.println("THE MAKE OF THIS CAR IS " + make);
        System.out.println("THE MODEL OF THIS CAR IS " + model);
        System.out.println("THE YEAR OF THIS CAR IS " + year);
    }

    public static void main(String[] args) {
        Car car1 = new Car("Maruti", "1997", 2002);

        car1.displayDetails();
    }
}
