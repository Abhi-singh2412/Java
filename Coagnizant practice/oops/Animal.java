public class Animal {

    public void makesound() {
        System.out.println("THE ANIMAL MAKES SOUND");
    }

    public static void main(String[] args) {
        Animal a = new Animal();
        dog d = new dog();

        a.makesound();
        d.makesound();
    }

}

class dog extends Animal {
    @Override
    public void makesound() {
        System.out.println("THE DOG BARKS");
    }
}