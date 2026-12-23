package me.nobugs.lesson.homeWork12.complex_task2;

import java.util.regex.Pattern;

public class UserValidator  {
    public static boolean validationEnabled = true;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");

    public void validate(User user) throws InvalidUserException {
        if (!validationEnabled) {
            return;
        }
        if (user.getName() == null || user.getName().isEmpty() || !Character.isUpperCase(user.getName().charAt(0))) {
            throw new InvalidUserException("Invalid name: " + user.getName());
        }
        if (user.getAge() == 0 || user.getAge() < 18 || user.getAge() > 100) {
            throw new InvalidUserException("Invalid age: " + user.getAge());
        }
        if (user.getEmail() == null || !EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
            throw new InvalidUserException("Invalid email: " + user.getEmail());
        }
    }
    }
