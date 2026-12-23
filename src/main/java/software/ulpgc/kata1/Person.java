package software.ulpgc.kata1;

import java.time.LocalDate;
import java.time.Period;

public class Person {
    private final String name;
    private final LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank");
        if (birthDate == null) throw new IllegalArgumentException("Birth date is required");
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int calculateAge(LocalDate date) {
        if (date.isBefore(birthDate)) throw new IllegalArgumentException("Date must not be before the birth date");
        return Period.between(birthDate, date).getYears();
    }
}
