package Polymorphism;

public class Car extends Vehicle {

    @Override
    void service() {
        super.service();
        System.out.println("AC AND STEPNEY ALSO NEEDS SERVICING ");
    }

}
