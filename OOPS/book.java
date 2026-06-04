public class book {

    String title;
    String author;
    int isbn;
    static int totalbooks;

    public void borrowBook() {
        System.out.println("Borrowing book: " + title);
        totalbooks++;
    }

    public void returnBook() {
        System.out.println("Returning book: " + title);
        totalbooks--;
    }

    static void displaytotalbooks() {
        System.out.println("TOTAL BOOKS IN THE LIBRARY ARE " + totalbooks);
    }

    public static void main(String[] args) {
        book b1 = new book();
        b1.title = "Java";
        b1.author = "abhi";
        b1.isbn = 123;
        book.totalbooks = 100;
        b1.borrowBook();
        book.displaytotalbooks();
        b1.returnBook();
        book.displaytotalbooks();

    }
}
