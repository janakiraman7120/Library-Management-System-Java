package library;

public abstract class User {

    protected int userId;
    protected String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public abstract double calculateFine(int daysLate);
}
