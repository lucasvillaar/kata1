package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LocalDate dueDate = LocalDate.of(2027, 1, 15);
        Task task = new Task("Submit kata 1", dueDate, false);

        System.out.println("Title: " + task.getTitle());
        System.out.println("Due date: " + task.getDueDate());
        System.out.println("Completed: " + task.isCompleted());
        System.out.println("Status on the due date: " + task.calculateStatus(dueDate));
        System.out.println("Status one day later: " + task.calculateStatus(dueDate.plusDays(1)));
    }
}
