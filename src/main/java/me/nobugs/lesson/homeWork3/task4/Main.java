package me.nobugs.lesson.homeWork3.task4;

public class Main {
    public static void main(String[] args) {
        University student1 = new University(4212,"Джек");
        University student2 = new University(4213,"Майкл");
        University student3 = new University(4214,"Гарик");

        University.changeUniversityName("Gaolikin");
        student1.printInfo();
        student2.printInfo();
        student3.printInfo();

    }
}
