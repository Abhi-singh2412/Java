import java.util.Scanner;

public class leap_year {

    public void checker(int year) {
        if (year % 400 == 0) {
            System.out.println("THIS IS AN LEAP YEAR");
        } else if (year % 100 == 0) {
            System.out.println("THIS IS NOT AN LEAP YEAR");
        } else if (year % 4 == 0) {
            System.out.println("THIS IS AN LEAP YEAR");
        } else {
            System.out.println("THIS IS NOT AN LEAP YEAR");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year to check if it is an leap year or not");
        int year = sc.nextInt();
        leap_year y = new leap_year();
        y.checker(year);

    }
}
