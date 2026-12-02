package me.nobugs.lesson.homeWork7.tasksException.task4;

public class main {
    public static void main(String[] args) {
        checkEmail("test@mail.ru");
        checkEmail("testmail.ru");

    }


    public static void checkEmail (String email) throws InvalidEmailException {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new InvalidEmailException("Неверный email: " + email);
        }
        System.out.println("Email в порядке: " + email);
    }
}
