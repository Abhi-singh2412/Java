import java.util.Scanner;

public class Method_overloading {

    public int sum(int a, int b) {
        return a + b;
    }

    public int sum(int a, int b, int c) {
        return a + b + c;
    }

    public double sum(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("PLEASE ENTER THE FIRST NUMBER");
        int num1 = sc.nextInt();

        System.out.println("PLEASE ENTER THE SECOND NUMBER");
        int num2 = sc.nextInt();

        System.out.println("PLEASE ENTER THE THIRD NUMBER");
        int num3 = sc.nextInt();

        Method_overloading m = new Method_overloading();
        System.out.println(m.sum(num1, num2));
        System.out.println(m.sum(num1, num2, num3));

    }
}
