class Task4 {
    public static void main(String[] args) {

        int year = 2026;

        if (year % 400 != 0  && year%100==0) {
            System.out.println("THIS IS not a leap year");

        }else if (year % 4 == 0) {
            System.out.println("THIS IS A LEAP YEAR");

        } else {
            System.out.println("THIS IS NOT A LEAP YEAR");
        }
    }
}