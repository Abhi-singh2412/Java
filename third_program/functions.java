import java.util.*;

public class functions{

    public static int calculatesum(int a  , int b , int c){
        int sum = a+b+c;
        return sum;
    }
    public static void main(String[] args){
        int sum = calculatesum(1,2,3);
        System.out.println(sum);
    }
}