import java.util.ArrayList;

public class array {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(7);

        // first i will claculae the sum

        int sum = 0;

        for (int i = 0; i < arr.size(); i++) {
            sum += arr.get(i);
        }

        System.out.println("THE SUM OF THE ARRAY IS " + sum);

        // now i will calculate the avg of the array

        System.out.println("THE AVG OF THE ELEMENTS IN THE ARRAY IS " + sum / arr.size());
    }
}
