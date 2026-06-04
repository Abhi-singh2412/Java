import java.util.*;

public class Task1{
    public static void greet(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();

        System.out.println("HELLO" + name);
    }
    public static int sum(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter a number");

        int number = sc.nextInt();

        return number;

    }
    public static void main(String[] args){

        greet();

        int num1 = sum();
        int num2 = sum();

        System.out.println(num1 + num2);
    }
}