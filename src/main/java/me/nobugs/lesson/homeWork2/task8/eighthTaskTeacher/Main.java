package me.nobugs.lesson.homeWork2.task8.eighthTaskTeacher;

public class Main {
    public static void main(String[] args) {
        Teacher t = new Teacher("Лариса Ивановна","Физика");
        t.printInfo();
        t.setSubject("Математика");
        t.printInfo();

    }
}
