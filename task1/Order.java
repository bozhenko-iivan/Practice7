package ua.university.task1;

public record Order(long id, String userEmail, long totalCents) {
    public Order {
        if (id <= 0) {
            throw new IllegalArgumentException("Id can't be negative");
        }
        if (!userEmail.contains("@")) {
            throw new IllegalArgumentException("Email address is invalid");
        }
        if (totalCents < 0) {
            throw new IllegalArgumentException("Total Cents can't be zero");
        }
    }

    @Override
    public String toString() {
        return ("id: " + id + ", userEmail: " + userEmail + ", totalCents: " + totalCents);
    }
}