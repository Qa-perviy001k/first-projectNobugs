package me.nobugs.lesson.lessonJavaCode;

public class UserInfo { // определение класса , включает в себя модификатор доступа, ключевое слово класс и имя

    private static final String DEFAULT_NAME = "unknown";
    private String name; // обьявление поля класса с типом данных String и именем name
    private int age;


    public void printInfo() {
        System.out.println("Имя: " + name); // вызов расчпечатывания в консоль с новой строки с аргументом имя конкатенированное с полем name
        System.out.println("Возраст: " + age);
    }


    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;


    }

    public static void main(String[] args) { // определние метода main (точка входа)
        UserInfo userInfo = new UserInfo();

     userInfo.setName("Олег");
     userInfo.setAge(21);
     userInfo.printInfo();

    }


}
