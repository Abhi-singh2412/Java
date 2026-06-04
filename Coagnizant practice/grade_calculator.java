import java.util.Scanner;

public class grade_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your total marks");
        int num = sc.nextInt();

        if (num >= 90 && num <= 100) {
            System.out.println("YOU GOT A GRADE");
        } else if (num >= 80 && num <= 89) {
            System.out.println("YOU GOT B GRADE");
        } else if (num >= 70 && num <= 79) {
            System.out.println("YOU GOT C GRADE");
        } else if (num >= 60 && num <= 69) {
            System.out.println("YOU GOT D GRADE");
        } else {
            System.out.println("YOU GOT F GRADE");
        }

    }
}