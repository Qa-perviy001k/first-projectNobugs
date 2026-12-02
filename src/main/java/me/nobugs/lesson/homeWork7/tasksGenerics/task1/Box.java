package me.nobugs.lesson.homeWork7.tasksGenerics.task1;

public class Box <T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
