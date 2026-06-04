package exception_handling;

import java.util.*;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        try {

            int result = n1 / n2;
            System.out.println("The result of division is " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception caught" + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }

}
