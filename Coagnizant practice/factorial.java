import java.util.Scanner;

public class factorial {

    public long calculate(long num) {

        for (long i = num - 1; i >= 1; i--) {
            num = num * i;
        }
        return num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("PLEASE ENTER THE NUMBER TO CALCULATE THE FACTORIAL");

        long number = sc.nextInt();

        factorial f = new factorial();

        long ans = f.calculate(number);

        System.out.printf("THE FACTORIAL OF THE NUMBER %d is %d", number, ans);

    }
}
