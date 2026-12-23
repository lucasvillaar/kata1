package software.ulpgc.kata1;

import java.time.LocalDate;

public class Task {
    private final String title;
    private final LocalDate dueDate;
    private final boolean completed;

    public Task(String title, LocalDate dueDate, boolean completed) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title must not be blank");
        if (dueDate == null) throw new IllegalArgumentException("Due date is required");
        this.title = title;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public TaskStatus calculateStatus(LocalDate date) {
        if (completed) return TaskStatus.COMPLETED;
        return date.isAfter(dueDate) ? TaskStatus.OVERDUE : TaskStatus.PENDING;
    }
}
