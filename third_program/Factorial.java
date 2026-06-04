public class Factorial{
    public static void main(String[] args){
        int number = 5;

        int ans = fact(number);

        System.out.println(ans);
    }
    public static int fact(int number){
        if(number==1 || number==0){
            return 1;
        }

        return number * fact(number-1);
    }
}