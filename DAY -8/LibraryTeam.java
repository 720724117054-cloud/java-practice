
import java.util.ArrayList;

class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        this(0, "Not Assigned", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        this.author = b.author;
        this.pages = b.pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook(ReferenceBook r) {
        super(r);
        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double lateFee(int days) {
        return 0;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James", 500
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark", 600, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Tech World", 2025,
            10, "Tech Publications"
        );

        Book b2 = new Book(b1);

        items.add(b1);
        items.add(r1);
        items.add(m1);
        items.add(b2);

        for (LibraryItem item : items) {

            System.out.println("\nLibrary Item Details");

            item.display();

            System.out.println(
                "Late Fee for 5 Days: Rs. " +
                item.lateFee(5)
            );
        }

        System.out.println("\nTotal Items Created: " +
                           LibraryItem.count);
    }
}
