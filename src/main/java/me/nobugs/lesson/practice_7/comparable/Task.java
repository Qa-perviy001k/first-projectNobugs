package me.nobugs.lesson.practice_7.comparable;

import java.util.Date;

public class Task implements Comparable<Task> {
    private String name;
    private Date date;

    public Task(String name, Date date) {
        this.name = name;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return STR."Task{name='\{name}', date=\{date}}";
    }

    // Возвращаем негативное число, если задача task более приорететная
    // (то есть дедлайн раньше чем у текущей задачи) this
    // Возвращаем 0, если задача task такого же приоритета
    // Возвращаем позитивное число, если задача task менее приоритетная
    @Override
    public int compareTo(Task task) {
        return this.date.compareTo(task.date);
    }
}
