import java.util.ArrayList;

public class fibonacci {
    public static void main(String[] args) {
        int n = 5;

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(0);
        arr.add(1);

        for (int i = 2; i < 5; i++) {
            int number = arr.get(i - 1) + arr.get(i - 2);
            arr.add(number);
        }
        System.out.println(arr.get(n - 1));
    }
}
