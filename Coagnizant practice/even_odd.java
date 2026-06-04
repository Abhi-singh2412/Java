import java.util.Scanner;

public class even_odd {

    int a;
    int b;

    public even_odd(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void check() {
        if (a % b == 0) {
            System.out.println("this is an even number");
        } else {
            System.out.println("this is an odd number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = sc.nextInt();
        System.out.println("please enter second number");
        int b = sc.nextInt();

        even_odd e = new even_odd(a, b);
        e.check();
        sc.close();
    }
}
