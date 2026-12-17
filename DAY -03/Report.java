import java.util.Scanner;
class Report {
    String title;
    String author;
    int pages;
    String format;
    boolean colour;

    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 1);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF", false);
    }

    private Report(String title, String author, int pages,
                   String format, boolean colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    static Report quick(String title) {
        return new Report(title, "Unknown", 1, "PDF", false);
    }

    static Report full(String title, String author, int pages) {
        return new Report(title, author, pages, "PDF", false);
    }

    static class Builder {
        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        boolean colour = false;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    void display() {
        System.out.println(title + " " + author + " " +
                pages + " " + format + " " + colour);
    }

    public static void main(String[] args) {

        Report r1 = new Report("Java", "Shopana", 10);
        Report r2 = Report.full("Java", "Shopana", 10);

        Report r3 = new Report.Builder("Java")
                .author("Shopana")
                .pages(10)
                .format("PDF")
                .colour(true)
                .build();

        r1.display();
        r2.display();
        r3.display();
    }
}