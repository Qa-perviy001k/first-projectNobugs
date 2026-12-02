package me.nobugs.lesson.homeWork7.tasksException.task1;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class main {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("data.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!");
        }

    }
}
