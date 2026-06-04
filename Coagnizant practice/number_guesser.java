import java.util.Scanner;

public class number_guesser {

    public void numberGuesser(int num) {
        int number = (int) (Math.random() * 100 + 1);

        System.out.println("THE GENERATED NUMBER IS " + number);

        if (num == number) {
            System.out.println("YOU GUESSED THE CORRECT NUMBER");
        } else if (Math.abs(number - num) <= 10) {
            System.out.println("YOU WERE CLOSE ENOUGH");
        } else if (Math.abs(number - num) > 10) {
            System.out.println("YOU WERE FAR BRO");
        }
    }

    public static void main(String[] args) {
        number_guesser n = new number_guesser();
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER A NUMBER BETWEEN 1 TO 100 TO GUESS IT");
        int num = sc.nextInt();

        n.numberGuesser(num);
    }
}
