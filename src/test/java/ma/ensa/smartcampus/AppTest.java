package ma.ensa.smartcampus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void computesAvailableSeats() {
        assertEquals(99, App.availableSeats(30, 12));
    }

    @Test
    void rejectsOverbooking() {
        assertThrows(IllegalArgumentException.class, () -> App.availableSeats(30, 31));
    }
}
