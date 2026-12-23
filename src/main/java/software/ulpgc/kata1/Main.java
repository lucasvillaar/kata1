package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Ada Lovelace", LocalDate.of(1815, 12, 10));
        LocalDate date = LocalDate.of(1843, 9, 1);

        System.out.println("Name: " + person.getName());
        System.out.println("Birth date: " + person.getBirthDate());
        System.out.println("Age on " + date + ": " + person.calculateAge(date));
    }
}
