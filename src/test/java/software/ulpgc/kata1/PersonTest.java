package software.ulpgc.kata1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PersonTest {
    private static final LocalDate BIRTH_DATE = LocalDate.of(2000, 5, 20);
    private final Person person = new Person("Ada", BIRTH_DATE);

    @Test
    void exposes_its_attributes() {
        assertEquals("Ada", person.getName());
        assertEquals(BIRTH_DATE, person.getBirthDate());
    }

    @Test
    void does_not_count_the_current_year_before_the_birthday() {
        assertEquals(19, person.calculateAge(LocalDate.of(2020, 5, 19)));
    }

    @Test
    void counts_the_current_year_from_the_birthday() {
        assertEquals(20, person.calculateAge(LocalDate.of(2020, 5, 20)));
    }

    @Test
    void rejects_dates_before_birth() {
        assertThrows(IllegalArgumentException.class, () -> person.calculateAge(BIRTH_DATE.minusDays(1)));
    }

    @Test
    void rejects_missing_data() {
        assertThrows(IllegalArgumentException.class, () -> new Person(" ", BIRTH_DATE));
        assertThrows(IllegalArgumentException.class, () -> new Person("Ada", null));
    }
}
