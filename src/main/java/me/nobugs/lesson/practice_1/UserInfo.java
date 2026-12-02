package me.nobugs.lesson.practice_1;

public class UserInfo {
    private static final String DEFAULT_NAME = "unknown";// определение класса
    private String name; // обьявление поля класса с типом данных String и именем.
    private int age;

    public void printInfo() {
        System.out.println("Имя: " + name); // вызов распечатывания в консоль с аргументом имя конкатенированное с полем нейм.
        System.out.println("Возраст: " + age);
    }


    public void setName(String name) {  // создаю сеттер для присваивания значения.
        this.name = name; // текущему экземпляру присваиваю новое значение
    }

    public void setAge(int age) {
        this.age = age;
    }


    public static void main(String[] args) { // определение метода main (точка входа)
        UserInfo userInfo = new UserInfo(); // Создаю новый обьект через оператор new, обьявляю переменную с типом данных усеринфо и
        // менем усеринфо
        // и инициализирую переменную с помощью оператора new и вызова конструктура по умолчанию юзер инфо

        userInfo.setName("Олег");  // обращаюсь к обьекту вызываю сеттер.
        userInfo.setAge(21);
        userInfo.printInfo();




    }
}
