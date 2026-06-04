public class Task6{
    public static void main(String[] args){
        int age = 43;


        if(age>60){
            System.out.println("SENIOR");
        }else if(age < 60 && age >=20){
            System.out.println("ADULT");
        }else if(age < 20 && age >= 13){
            System.out.println("Teen");
        }else{
            System.out.println("CHILD");
        }
    }
}