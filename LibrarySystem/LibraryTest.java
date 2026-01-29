// LibraryTest.java
public class LibraryTest {

    public static void main(String[] args) {

        // Create library
        Library lib = new Library("City Library", "Downtown");

        // Add books
        Library.Book b1 = new Library.Book("1234567890", "Java Basics", "Alice");
        Library.Book b2 = new Library.Book("0987654321", "Data Structures", "Bob");
        Library.Book b3 = new Library.Book("1122334455", "Algorithms", "Carol");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        // Register members
        Library.LibraryMember m1 = lib.new LibraryMember("M001", "David");
        Library.LibraryMember m2 = lib.new LibraryMember("M002", "Eva");

        lib.registerMember(m1);
        lib.registerMember(m2);

        // Borrow books
        m1.borrowBook(b1);
        m2.borrowBook(b2);
        m2.borrowBook(b1); // Already borrowed

        // Return books
        m1.returnBook(b1);
        m2.borrowBook(b1); // Now available

        // Display info
        System.out.println("\n--- Library Info ---");
        lib.displayLibraryInfo();

        System.out.println("\n--- Members Info ---");
        m1.displayMemberInfo();
        System.out.println();
        m2.displayMemberInfo();
    }
}

