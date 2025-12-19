package library;

import java.util.ArrayList;

public class Library implements Borrowable {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println(
                    book.getBookId() + " | " +
                            book.getTitle() + " | Available: " +
                            book.isAvailable()
            );
        }
    }

    @Override
    public void issueBook(Book book) {
        if (book != null && book.isAvailable()) {
            book.issueBook();
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available.");
        }
    }

    @Override
    public void returnBook(Book book) {
        if (book != null) {
            book.returnBook();
            System.out.println("Book returned successfully.");
        }
    }
}
