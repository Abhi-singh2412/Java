import java.util.*;

public class Task3{
    public static void main(String[] args){
        System.out.println("We will calculate the area of the triangle ");

        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(0.5*(h*b));
        sc.close();
    }
}