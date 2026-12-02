package me.nobugs.lesson.homeWork7.tasksGenerics.task1;

public class main {
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.setValue("Привет");
        System.out.println(box.getValue());

        Box<Integer> numBox = new Box<>();
        numBox.setValue(42);
        System.out.println(numBox.getValue());
    }
}
