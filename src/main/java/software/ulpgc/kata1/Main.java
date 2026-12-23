package software.ulpgc.kata1;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Grace Hopper", 2026, 42);

        System.out.println("Name: " + student.getName());
        System.out.println("Enrollment year: " + student.getEnrollmentYear());
        System.out.println("Number: " + student.getNumber());
        System.out.println("Identifier: " + student.formatIdentifier());
    }
}
