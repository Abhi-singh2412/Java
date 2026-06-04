public interface Playable {

    // when we have an interface then that class is technically an abstract class
    // and all the function inside it is like just function without any body just
    // like abstract function
    public void play();
}

class test implements Playable {
    @Override
    public void play() {
        System.out.println("I LOVE PLAYING");
    }

    public static void main(String[] args) {

        test t = new test();
        t.play();
    }
}
