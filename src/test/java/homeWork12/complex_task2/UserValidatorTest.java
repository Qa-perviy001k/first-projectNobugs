package homeWork12.complex_task2;

import me.nobugs.lesson.homeWork12.complex_task2.InvalidUserException;
import me.nobugs.lesson.homeWork12.complex_task2.User;
import me.nobugs.lesson.homeWork12.complex_task2.UserValidator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserValidatorTest {
    private final UserValidator validator = new UserValidator();

    @AfterEach
    void turnValidationBackOn() {
        UserValidator.validationEnabled = true;
    }

    @Test
    void validUserPasses() {
        assertDoesNotThrow(() -> validator.validate(new User("Anna", 25, "anna@mail.ru")));
    }

    @Test
    void nameWithSmallLetterFails() {
        assertThrows(InvalidUserException.class, () -> validator.validate(new User("anna", 25, "anna@mail.ru")));
    }

    @Test
    void emptyNameFails() {
        assertThrows(InvalidUserException.class, () -> validator.validate(new User("", 25,"anna@mail.ru")));
    }

    @Test
    void ageBorders() {
        assertDoesNotThrow(() -> validator.validate(new User("Anna", 18, "anna@mail.ru")));
        assertDoesNotThrow(() -> validator.validate(new User("Anna", 100, "anna@mail.ru")));

        assertThrows(InvalidUserException.class, ()-> validator.validate(new User("Anna", 101,"anna@mail.ru")));
        assertThrows(InvalidUserException.class, ()-> validator.validate(new User("Anna", 17,"anna@mail.ru")));
        assertThrows(InvalidUserException.class, ()-> validator.validate(new User("Anna", 0,"anna@mail.ru")));
        assertThrows(InvalidUserException.class, ()-> validator.validate(new User("Anna", -5,"anna@mail.ru")));
    }

    @Test
    void shouldThrowWhenNameOrEmailIsNull() {
        assertThrows(InvalidUserException.class, ()-> validator.validate(new User(null, 25, "anna@mail.ru")));
        assertThrows(InvalidUserException.class, ()-> validator.validate(new User("Anna", 25, null)));
    }


    @Test
    void badEmailFails() {
        assertThrows(InvalidUserException.class, () -> validator.validate(new User("Anna", 25, "no-at-symbol")));
    }

    @Test
    void disableValidationSkipChecks() {
        UserValidator.validationEnabled = false;
        assertDoesNotThrow(() -> validator.validate(new User("oleg", 5, "bad")));
    }
}
