import java.util.*;

public class Task3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int sum = 0;

        int number = 1;

        while(number <= n){
            sum+=number;
            number+=2;

        }
        System.out.println(sum);
        sc.close();
    }
}