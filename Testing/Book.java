package Testing;

public class Book extends LibraryItem {
    String isbn = "123";

    public static void main(String[] args) {
        Book b = new Book();
        b.checkout();
        b.returnItem();
    }

}
