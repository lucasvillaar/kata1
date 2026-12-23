package software.ulpgc.kata1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskTest {
    private static final LocalDate DUE_DATE = LocalDate.of(2027, 1, 15);
    private final Task task = new Task("Submit kata", DUE_DATE, false);

    @Test
    void exposes_its_attributes() {
        assertEquals("Submit kata", task.getTitle());
        assertEquals(DUE_DATE, task.getDueDate());
        assertFalse(task.isCompleted());
    }

    @Test
    void is_pending_until_the_end_of_the_due_date() {
        assertEquals(TaskStatus.PENDING, task.calculateStatus(DUE_DATE));
    }

    @Test
    void is_overdue_after_the_due_date() {
        assertEquals(TaskStatus.OVERDUE, task.calculateStatus(DUE_DATE.plusDays(1)));
    }

    @Test
    void stays_completed_after_the_due_date() {
        Task completed = new Task("Submit kata", DUE_DATE, true);
        assertEquals(TaskStatus.COMPLETED, completed.calculateStatus(DUE_DATE.plusDays(1)));
    }

    @Test
    void rejects_missing_data() {
        assertThrows(IllegalArgumentException.class, () -> new Task(" ", DUE_DATE, false));
        assertThrows(IllegalArgumentException.class, () -> new Task("Submit kata", null, false));
    }
}
