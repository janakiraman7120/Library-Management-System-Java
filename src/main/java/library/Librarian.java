package library;

public class Librarian extends User {

    public Librarian(int userId, String name) {
        super(userId, name);
    }

    @Override
    public double calculateFine(int daysLate) {
        return 0;   // No fine for librarian
    }
}
