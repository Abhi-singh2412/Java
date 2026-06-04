package Testing;

public class LibraryItem {

    int itemid;

    String title;

    String author;

    public void checkout() {
        System.out.println("YOU CHECKED OUT THE ITEM");
    }

    public void returnItem() {
        System.out.println("YOU RETURNED THE ITEM");
    }
}
