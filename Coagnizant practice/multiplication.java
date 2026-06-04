import java.util.Scanner;

public class multiplication {

    public void table(int num) {
        for (int i = 1; i <= 10; i++) {
            int number = num * i;
            System.out.printf("%d * %d = %d", num, i, number);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("PLEASE ENTER AN NUMBER TO GENERATE THE MULTIPLICATION TABLE FOR IT ");
        int num = sc.nextInt();

        multiplication m = new multiplication();
        m.table(num);
    }
}
