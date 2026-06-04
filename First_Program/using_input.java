import java.util.*;

class using_input{
    public static void main(String[] args){
        System.out.println("Hey please enter you name");
        Scanner sc = new Scanner(System.in);
        String Name = sc.nextLine();
        System.out.println("Hey" + Name);
        int age = sc.nextInt();
        System.out.println("Hey your age is" + age);
        sc.close();

    }
}