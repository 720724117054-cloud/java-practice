class Book {
    String title;
    String author;
    int bookId;

    Book(String title) {
        this(title, "Unknown");
    }

    Book(String title, String author) {
        this(title, author, 0);
    }

    Book(String title, String author, int bookId) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
    }

    void display() {
        System.out.println(title + " " + author + " " + bookId);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(Book b) {
        System.out.println(name + " borrowed " + b.title);
    }

    void borrow(Book b, int days) {
        System.out.println(name + " borrowed " +
                b.title + " for " + days + " days");
    }

    void borrow(Book... books) {
        for (Book b : books) {
            System.out.println(name + " borrowed " + b.title);
        }
    }

    long calculateFine(int days) {
        return Math.max(0, days - 14) * 2L;
    }

    long calculateFine(long milliseconds) {
        long days = milliseconds / (24L * 60 * 60 * 1000);
        return calculateFine((int) days);
    }

    long calculateFine(int days, boolean isPremiumMember) {
        long fine = calculateFine(days);

        return isPremiumMember ? fine / 2 : fine;
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java");
        Book b2 = new Book("Python", "James", 101);
        Book b3 = new Book("C", "Dennis", 102);

        Member m = new Member("Shopana");

        m.borrow(b1);
        m.borrow(b2, 7);

        // Varargs method
        m.borrow(b1, b2, b3);

        System.out.println("Fine for 20 days: Rs." +
                m.calculateFine(20));

        // long argument selects the milliseconds overload.
        System.out.println("Fine using milliseconds: Rs." +
                m.calculateFine(20L * 24 * 60 * 60 * 1000));

        System.out.println("Premium fine: Rs." +
                m.calculateFine(20, true));

        // Widening: int can widen to long.
        long fine = m.calculateFine(20);
        System.out.println("Widened result: Rs." + fine);
    }
}