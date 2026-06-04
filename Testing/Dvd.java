package Testing;

public class Dvd extends LibraryItem {
    int duration;

    public static void main(String[] args) {
        Dvd d = new Dvd();
        d.checkout();
        d.returnItem();

    }
}
