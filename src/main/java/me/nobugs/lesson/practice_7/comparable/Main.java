package me.nobugs.lesson.practice_7.comparable;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

public class Main {
    static void main(String[] args) {
        LocalDate yesterday = LocalDate.now().minusDays(1);
        LocalDate tomorrow = LocalDate.now().plusDays(1);


        Task washDishes = new Task("Помыть посуду", Date.from(tomorrow.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        Task cleanFlor = new Task("Помыть пол", Date.from(yesterday.atStartOfDay(ZoneId.systemDefault()).toInstant()));


        TaskManager taskManager = new TaskManager();
        taskManager.addTask(cleanFlor);
        taskManager.addTask(washDishes);
        System.out.println(taskManager.sortByDeadline());

        taskManager.removeTaskByName("Помыть пол");
        taskManager.removeTaskByName("Забрать из детсада");
    }
}
