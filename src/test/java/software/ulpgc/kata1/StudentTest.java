package software.ulpgc.kata1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentTest {
    @Test
    void exposes_its_attributes() {
        Student student = new Student("Grace", 2026, 42);
        assertEquals("Grace", student.getName());
        assertEquals(2026, student.getEnrollmentYear());
        assertEquals(42, student.getNumber());
    }

    @Test
    void pads_short_numbers_in_the_identifier() {
        assertEquals("2026-00042", new Student("Grace", 2026, 42).formatIdentifier());
    }

    @Test
    void keeps_long_numbers_complete_in_the_identifier() {
        assertEquals("2026-123456", new Student("Grace", 2026, 123456).formatIdentifier());
    }

    @Test
    void rejects_invalid_data() {
        assertThrows(IllegalArgumentException.class, () -> new Student(" ", 2026, 42));
        assertThrows(IllegalArgumentException.class, () -> new Student("Grace", 0, 42));
        assertThrows(IllegalArgumentException.class, () -> new Student("Grace", 2026, 0));
    }
}
