package library;

public class Student extends User {

    public Student(int userId, String name) {
        super(userId, name);
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 2.0;   // ₹2 per day fine
    }
}
