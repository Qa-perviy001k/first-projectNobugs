package me.nobugs.lesson.homeWork7.tasksException.task1;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("data.txt")) {
            System.out.println("Файл открыт");
        } catch (IOException e) {
            System.out.println("Файл не найден!");
        }

    }
}
