import java.util.Scanner;

public class string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("PLEASE ENTER THE STRING TO BE REVERSED");

        String s = sc.next();

        int n = s.length();

        int i = 0;

        int j = n - 1;

        char[] arr = s.toCharArray();

        while (i <= j) {
            char temp = arr[i];

            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        System.out.println(new String(arr));
        sc.close();
    }

}
