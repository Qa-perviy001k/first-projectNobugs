package homeWork12.complex_task6;

import me.nobugs.lesson.homeWork12.complex_task6.Priority;
import me.nobugs.lesson.homeWork12.complex_task6.Status;
import me.nobugs.lesson.homeWork12.complex_task6.Task;
import me.nobugs.lesson.homeWork12.complex_task6.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    private TaskService<Integer> service;
    private final Task<Integer> late = new Task<>(1, Status.NEW, Priority.HIGH, LocalDate.of(2027, 1, 15));
    private final Task<Integer> early = new Task<>(2, Status.DONE, Priority.LOW, LocalDate.of(2026, 12, 20));
    private final Task<Integer> middle = new Task<>(3, Status.NEW, Priority.MEDIUM, LocalDate.of(2027, 1, 5));

    @BeforeEach
    void setUp() {
        service = new TaskService<>();
        service.addTask(late);
        service.addTask(early);
        service.addTask(middle);
    }

    @Test
    void addTaskAddsNewTask() {
        Task<Integer> extra = new Task<>(4, Status.IN_PROGRESS, Priority.LOW, LocalDate.of(2027, 2, 1));
        service.addTask(extra);
        assertEquals(List.of(extra), service.filterByStatus(Status.IN_PROGRESS));
    }

    @Test
    void addTaskWithExistingIdThrows() {
        Task<Integer> duplicate = new Task<>(1, Status.DONE, Priority.LOW, LocalDate.of(2027,3,1));
        assertThrows(IllegalArgumentException.class, () -> service.addTask(duplicate));
    }

    @Test
    void filterByStatus() {
        assertEquals(List.of(late, middle), service.filterByStatus(Status.NEW));
    }

    @Test
    void filterByPriority() {
        assertEquals(List.of(late), service.filterByPriority(Priority.HIGH));
        assertEquals(List.of(middle), service.filterByPriority(Priority.MEDIUM));
        assertEquals(List.of(early), service.filterByPriority(Priority.LOW));
    }

    @Test
    void sortByDate() {
        assertEquals(List.of(early, middle, late), service.sortByDate());
    }

    @Test
    void removeTskById() {
        assertTrue(service.removeTask(2));
        assertFalse(service.removeTask(2));
    }
}
