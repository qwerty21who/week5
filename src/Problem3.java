
class Book {

    private String title;
    private String author;

    public Book(String title, String author) {
        this.title  = title;
        this.author = author;
    }


    public String getTitle() { return title; }
}


class Professor {

    private String name;

    public Professor(String name) {
        this.name = name;
    }
    public String getName() { return name; }
}


class LibrarySystem {


    public void checkout(Professor p, Book b) {
        System.out.println(p.getName()
            + " has checked out \"" + b.getTitle() + "\" for research.");
    }
}

public class Problem3{

    public static void main(String[] args) {

        Professor prof1 = new Professor("Dr. Smith");
        Professor prof2 = new Professor("Dr. Yilmaz");

        Book book1 = new Book("Clean Code",           "Robert C. Martin");
        Book book2 = new Book("Design Patterns",      "Gang of Four");
        Book book3 = new Book("The Pragmatic Programmer", "Hunt & Thomas");

        LibrarySystem library = new LibrarySystem();

        System.out.println("=== Library Checkouts ===");

        library.checkout(prof1, book1);
        library.checkout(prof1, book3);
        library.checkout(prof2, book2);

    }
}
