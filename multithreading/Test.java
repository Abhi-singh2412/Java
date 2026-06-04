package multithreading;

public class Test {
    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        for (int i = 1; i < 1000; i++) {
            System.out.print(i + "a");
        }

        for (int j = 1; j < 1000; j++) {
            System.out.print(j + "b");
        }

        for (int k = 1; k < 1000; k++) {
            System.out.print(k + "c");
        }

        long end = System.currentTimeMillis();

        System.out.println("Time taken = " + (end - start) + " ms");
    }
}