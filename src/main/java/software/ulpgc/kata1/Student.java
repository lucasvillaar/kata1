package software.ulpgc.kata1;

public class Student {
    private final String name;
    private final int enrollmentYear;
    private final int number;

    public Student(String name, int enrollmentYear, int number) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank");
        if (enrollmentYear <= 0) throw new IllegalArgumentException("Enrollment year must be positive");
        if (number <= 0) throw new IllegalArgumentException("Number must be positive");
        this.name = name;
        this.enrollmentYear = enrollmentYear;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public int getNumber() {
        return number;
    }

    public String formatIdentifier() {
        return String.format("%04d-%05d", enrollmentYear, number);
    }
}
