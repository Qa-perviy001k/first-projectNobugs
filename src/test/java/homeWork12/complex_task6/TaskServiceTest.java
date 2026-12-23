package homeWork12.complex_task6;

import me.nobugs.lesson.homeWork12.complex_task6.Task;
import me.nobugs.lesson.homeWork12.complex_task6.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    private TaskService<Integer> service;
    private Task<Integer> late = new Task<>(1, "NEW", 3, LocalDate.of(2027, 1, 15));
    private Task<Integer> early = new Task<>(2, "DONE", 1, LocalDate.of(2026, 12, 20));
    private Task<Integer> middle = new Task<>(3, "NEW", 2, LocalDate.of(2027, 1, 5));

    @BeforeEach
    void setUp() {
        service = new TaskService<>();
        service.addTask(late);
        service.addTask(early);
        service.addTask(middle);
    }

    @Test
    void filterByStatus() {
        assertEquals(List.of(late, middle), service.filterByStatus("NEW"));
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
