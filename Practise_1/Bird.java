package Practise_1;

public abstract class Bird implements Flyable {
    void dance() {
        System.out.println("THE BIRD LOVES TO FLy");
    }

    // here i have not re defined the fly method of the interface because i have
    // declared this class as abstract as well
}
