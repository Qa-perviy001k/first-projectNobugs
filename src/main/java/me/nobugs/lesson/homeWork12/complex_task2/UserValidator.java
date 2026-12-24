package me.nobugs.lesson.homeWork12.complex_task2;
import java.util.regex.Pattern;

public class UserValidator {
    public static boolean validationEnabled = true;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");

    public void validate(User user) throws InvalidUserException {
        if (!validationEnabled) {
            return;
        }
        checkName(user.getName());
        checkAge(user.getAge());
        checkEmail(user.getEmail());
    }

    public void checkName(String name) throws InvalidUserException {
        if (name == null || name.isEmpty() || !Character.isUpperCase(name.charAt(0))) {
            throw new InvalidUserException("Invalid name: " + name);
        }

    }

    private void checkAge(int age) throws InvalidUserException {
        if (age < 18 || age > 100) {
            throw new InvalidUserException("Invalid age: " + age);
        }
    }

    public void checkEmail(String email) throws InvalidUserException {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidUserException("Invalid email: " + email);
        }
    }
}
