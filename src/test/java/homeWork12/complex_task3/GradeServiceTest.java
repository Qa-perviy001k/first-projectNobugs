package homeWork12.complex_task3;

import me.nobugs.lesson.homeWork12.complex_task3.GradeService;
import me.nobugs.lesson.homeWork12.complex_task3.InvalidGradeException;
import me.nobugs.lesson.homeWork12.complex_task3.StudentGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GradeServiceTest {
    private GradeService<Integer> service;

    @BeforeEach
    void setUp() {
        service = new GradeService<>();
    }

    @Test
    void averageBySubject() throws InvalidGradeException {
        GradeService<Integer> service = new GradeService<>();
        service.addGrade(new StudentGrade<>("Anna", "Math", 5));
        service.addGrade(new StudentGrade<>("Oleg", "Math", 4));
        service.addGrade(new StudentGrade<>("Anna", "Java", 2));
        assertEquals(4.5, service.getAverage("Math"), 0.001);
    }

    @Test
    void negativeGradeThrows() {
        GradeService<Integer> service = new GradeService<>();
        assertThrows(InvalidGradeException.class, () -> service.addGrade(new StudentGrade<>("Anna", "Math", -1)));
    }

    @Test
    void zeroGradeIsAllowed() {
        assertDoesNotThrow(() -> service.addGrade(new StudentGrade<>("Anna", "Math", 0)));

    }
}

