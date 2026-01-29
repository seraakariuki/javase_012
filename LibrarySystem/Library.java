// Library.java
import java.util.ArrayList;

public class Library {

    private String name;
    private String location;
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    // Constructor
    public Library(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // -------- Static Nested Class --------
    public static class Book {
        private String isbn;
        private String title;
        private String author;
        private boolean isAvailable;

        public Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.isAvailable = true; // default available
        }

        public void displayBookInfo() {
            System.out.println("ISBN: " + isbn);
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Available: " + isAvailable);
        }
    }

    // -------- Inner Class --------
    public class LibraryMember {
        private String memberId;
        private String name;
        private ArrayList<Book> borrowedBooks = new ArrayList<>();

        public LibraryMember(String memberId, String name) {
            this.memberId = memberId;
            this.name = name;
        }

        public void borrowBook(Book book) {
            if (book.isAvailable) {
                borrowedBooks.add(book);
                book.isAvailable = false;
                System.out.println(name + " borrowed " + book.title);
            } else {
                System.out.println("Book " + book.title + " is not available.");
            }
        }

        public void returnBook(Book book) {
            if (borrowedBooks.remove(book)) {
                book.isAvailable = true;
                System.out.println(name + " returned " + book.title);
            } else {
                System.out.println(name + " did not borrow " + book.title);
            }
        }

        public void displayMemberInfo() {
            System.out.println("Member ID: " + memberId);
            System.out.println("Name: " + name);
            System.out.println("Borrowed Books:");
            for (Book b : borrowedBooks) {
                System.out.println(" - " + b.title);
            }
        }
    }

    // -------- Library Methods --------
    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(LibraryMember member) {
        members.add(member);
    }

    public void displayLibraryInfo() {
        System.out.println("Library: " + name + ", Location: " + location);
        System.out.println("Books in Library:");
        for (Book b : books) {
            b.displayBookInfo();
            System.out.println();
        }
    }
}

