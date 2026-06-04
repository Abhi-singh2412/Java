import java.util.Scanner;

public class Calculator {

    int a;
    int b;

    Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int addition() {
        return a + b;
    }

    public int substraction() {
        return a - b;
    }

    public long multiply() {
        return a * b;
    }

    public int division() {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("PLEASE ENTER THE FIRST NUMBER");
        int a = sc.nextInt();
        System.out.println("Please enter the second number");
        int b = sc.nextInt();

        Calculator c = new Calculator(a, b);

        System.out.println("ADDITION :" + c.addition());
        System.out.println("SUBSTRACTION :" + c.substraction());
        System.out.println("MULTIPLY :" + c.multiply());
        System.out.println("DIVISION :" + c.division());
        sc.close();

    }

}
