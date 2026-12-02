package me.nobugs.lesson.homeWork3.task6;

public class Main {
    public static void main(String[] args) {

        Person person1 = new Person("Виктор","Борисов","123-45-6789");
        Person person2 = new Person("Артем","Дубовик","123-45-6782");

        person1.printPersonInfo();
        person1.setFirstName("Игорь");
        person1.printPersonInfo();

    }
}
