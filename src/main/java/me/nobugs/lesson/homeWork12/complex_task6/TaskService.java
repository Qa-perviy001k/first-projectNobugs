package me.nobugs.lesson.homeWork12.complex_task6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskService<T> {
    private List <Task<T>> tasks = new ArrayList<>();

    public synchronized void addTask(Task<T> task) {
        tasks.add(task);
    }

    public synchronized boolean removeTask(T id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }

    public synchronized List<Task<T>> filterByStatus(String status) {
        return tasks.stream()
                .filter(task -> task.getStatus().equals(status))
                .toList();
    }

    public synchronized List<Task<T>> filterByPriority(int priority) {
        return tasks.stream()
                .filter(tasks -> tasks.getPriority() == priority)
                .toList();
    }

    public synchronized List<Task<T>> sortByDate() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDate))
                .toList();
    }
}
