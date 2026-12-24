package me.nobugs.lesson.homeWork12.complex_task3;

import java.util.ArrayList;
import java.util.List;

public class GradeService <T extends Number> {
    private final List<StudentGrade<T>> grades = new ArrayList<>();

    public synchronized void addGrade(StudentGrade<T> grade) throws InvalidGradeException {
        if (grade.getGrade().doubleValue() < 0) {
            throw new InvalidGradeException("Grade must not be negative: " + grade.getGrade());
        }
        grades.add(grade);
    }

    public synchronized double getAverage(String subject) {
        return grades.stream()
                .filter(grade -> grade.getSubject().equals(subject))
                .mapToDouble(grade -> grade.getGrade().doubleValue())
                .average()
                .orElseThrow(() -> new IllegalArgumentException("No grades for subject: " + subject));
    }
}
