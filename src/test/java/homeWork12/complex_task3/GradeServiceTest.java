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
        service.addGrade(new StudentGrade<>("Anna", "Math", 5));
        service.addGrade(new StudentGrade<>("Oleg", "Math", 4));
        service.addGrade(new StudentGrade<>("Anna", "Java", 2));
        assertEquals(4.5, service.getAverage("Math"), 0.001);
    }

    @Test
    void worksWithDoubleGrades() throws InvalidGradeException {
        GradeService<Double> doubleService = new GradeService<>();
        doubleService.addGrade(new StudentGrade<>("Anna","Math", 4.5));
        doubleService.addGrade(new StudentGrade<>("Anna","Math", 3.5));
        assertEquals(4.0, doubleService.getAverage("Math"), 0.001);
    }

    @Test
    void negativeGradeThrows() {
        assertThrows(InvalidGradeException.class, () -> service.addGrade(new StudentGrade<>("Anna", "Math", -1)));
    }

    @Test
    void zeroGradeIsAllowed() throws InvalidGradeException {
        service.addGrade(new StudentGrade<>("Anna","Math",0));
        assertEquals(0, service.getAverage("Math"), 0.001);
    }

    @Test
    void averageWithoutGradesThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.getAverage("History"));
    }
}

