package Testing;

public class Magazine extends LibraryItem {
    int issuenumber;

    public static void main(String[] args) {
        Magazine m = new Magazine();
        m.checkout();
        m.returnItem();
    }
}
