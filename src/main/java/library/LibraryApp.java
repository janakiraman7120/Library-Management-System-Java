package library;

public class LibraryApp {

    public static void main(String[] args) {

        // Create library
        Library library = new Library();

        // Create books
        Book b1 = new Book(1, "Clean Code", "Robert Martin");
        Book b2 = new Book(2, "Effective Java", "Joshua Bloch");

        // Add books to library
        library.addBook(b1);
        library.addBook(b2);

        // Create user
        Student student = new Student(101, "Raman");

        // Display books
        System.out.println("\nAvailable Books:");
        library.displayBooks();

        // Issue a book
        System.out.println("\nIssuing Book 1...");
        library.issueBook(b1);

        // Display books again
        System.out.println("\nAvailable Books After Issue:");
        library.displayBooks();

        // Fine calculation
        System.out.println("\nFine for 3 late days: ₹" +
                student.calculateFine(3));
    }
}
