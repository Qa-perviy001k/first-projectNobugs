package practice_11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для проверки, явялется ли палиндромом:
 * happy path:
 * - четное кол-во: "abba" -> true
 * - нечетное кол-во: "hah" -> true
 *  негативные кейсы:
 *  - "john" -> false
 * corner cases:
 * - "a" -> true
 * - "" -> true
 * - null -> IllegalArgumentException
 */

public class IsPalindromeTest extends StringProcessorTest {

    @ParameterizedTest
    @ValueSource(strings = {"abba", "hah",
    "a",""})
    public void userCanCheckIfValidStringIsPalindrome(String initialString) {

        boolean actualResult = stringProcessor.isPalindrome(initialString);

        assertTrue(actualResult);
    }

    @Test
    public void userCanCheckIfValidStringIsNotPalindrome() {

        String initialString = "john";

        boolean actualResult = stringProcessor.isPalindrome(initialString);

        assertFalse(actualResult);
    }

    @Test
    public void userCannotCheckIfNullStringIsPalindrome() {
        assertThrows(IllegalArgumentException.class, () -> {
            stringProcessor.reverse(null);
        } , "Checking if Null string is palindrome should lead to IllegalArgumentException");
    }
}
