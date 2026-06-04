package Polymorphism;

public class Calculator {

    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }

    double sum(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 numbers: " + calc.sum(10, 20));
        System.out.println("Sum of 3 numbers: " + calc.sum(10, 20, 30));
        System.out.println("Sum of 2 decimal numbers: " + calc.sum(10.5, 20.5));
    }

}
