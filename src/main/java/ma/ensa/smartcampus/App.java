package ma.ensa.smartcampus;

public class App {
    public static int availableSeats(int capacity, int reserved) {
        if (reserved < 0 || reserved > capacity) {
            throw new IllegalArgumentException("Invalid reservation count");
        }
        return capacity - reserved;
    }

    public static void main(String[] args) {
        System.out.println("SmartCampus - available seats: " + availableSeats(30, 12));
    }
}
