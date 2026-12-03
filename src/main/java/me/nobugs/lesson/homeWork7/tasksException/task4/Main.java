package me.nobugs.lesson.homeWork7.tasksException.task4;

public class Main {
    public static void main(String[] args) {
        checkEmail("test@mail.ru");
        checkEmail("test@.mail.ru");
    }


    public static void checkEmail (String email) throws InvalidEmailException {
        if (email == null || !email.matches(
                "[\\w+-]+(\\.[\\w+-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}")) {
            throw new InvalidEmailException("Неверный email: " + email);
        }
        System.out.println("Email в порядке: " + email);
    }
}
