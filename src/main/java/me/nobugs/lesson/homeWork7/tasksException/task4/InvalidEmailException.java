package me.nobugs.lesson.homeWork7.tasksException.task4;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String message) {
        super(message);
    }
}
