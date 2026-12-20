package homeWork10;


import me.nobugs.lesson.homeWork10.Methods;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class MethodsTest {
    private final Methods methods = new Methods();

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 100, 0, -2, -10})
    void isEvenReturnsTrueForEvenNumbers(int number) {
        assertTrue(methods.isEven(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 99, -1, -7})
    void isEvenReturnsFalseForOddNumbers(int number) {
        assertFalse(methods.isEven(number));
    }



    @ParameterizedTest
    @CsvSource({
            "hello, 2",
            "java, 2",
            "AEIOU, 5",
            "'', 0",
            "rhythm, 0",
            "bcd fgh, 0"
    })
    void countVowelsCountsVowels(String input, int expected) {
        assertEquals(expected, methods.countVowels(input));
    }

    @Test
    void countVowelsThrowsOnNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> methods.countVowels(null));
        assertEquals("Input cannot be null", e.getMessage());
    }


    @ParameterizedTest
    @CsvSource({
            "hello, olleh",
            "Java, avaJ",
            "a, a",
            "'', ''"
    })
    void reverseReversesString(String input, String expected) {
        assertEquals(expected, methods.reverse(input));
    }

    @Test
    void reverseReturnsNullForNull() {
        assertNull(methods.reverse(null));
    }

    @Test
    void findMaxReturnsMaxOfRegularArray() {
        assertEquals(7, methods.findMax(new int[]{3, 5, 7, 2}));
    }

    @Test
    void findMaxReturnsSingleElement() {
        assertEquals(42, methods.findMax(new int[]{42}));
    }

    @Test
    void findMaxWorksWithNegativeNumbers() {
        assertEquals(-1, methods.findMax(new int[]{-5, -1, -10}));
    }

    @Test
    void findMaxThrowsOnEmptyArray() {
        assertThrows(NoSuchElementException.class, ()-> methods.findMax(new int[]{}));
    }

    @ParameterizedTest
    @ValueSource(ints = {2020, 2024, 2000, 1600})
    void isLeapYearReturnsTrueForLeapYeara(int year) {
        assertTrue(methods.isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {2019, 2021, 2023})
    void isLeapYearReturnsFalseForRegulaYear(int year) {
        assertFalse(methods.isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(ints = {1900, 2100})
    void isLeapYearReturnsFalseForCenturyNitDivisibleBy400(int year) {
        assertFalse(methods.isLeapYear(year));
    }

    @ParameterizedTest
    @ValueSource(strings = {"test@example.com", "first.last@mail.ru" , "user-1@sub.domain.org"})
    void isValidEmailAcceptsCorrectEmail(String email) {
        assertTrue(methods.isValidEmail(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {"bad@.com", "no-at-symbol", "user@domain", "@example.com", ""})
    void isValidEmailRejectsIncorrectEmails(String email) {
        assertFalse(methods.isValidEmail(email));
    }

    @Test
    void isValidEmailReturnsFalseForNull() {
        assertFalse(methods.isValidEmail(null));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "7, 5040"
    })
    void factorialCalculatesValue(int n, int expected) {
        assertEquals(expected, methods.factorial(n));
    }

    @Test
    void factorialThrowsOnNegative() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> methods.factorial(-1));
        assertEquals("Negative numbers not allowed", e.getMessage());
    }

    @Test
    void findSecondMaxReturnsSecondLargest() {
        assertEquals(5, methods.findSecondMax(new int[]{3, 5, 7, 2}));
    }

    @Test
    void findSecondMaxWorksWithNegativeNumbers() {
        assertEquals(-2, methods.findSecondMax(new int[]{-1, -5, -2}));
    }

    @Test
    void findSecondThrowsWhenAllNumbersEqual() {
        assertThrows(NoSuchElementException.class, () -> methods.findSecondMax(new int[]{7, 7, 7}));
    }

    @Test
    void findSecondMaxTrowsInSingleElement() {
        assertThrows(IllegalArgumentException.class, () -> methods.findSecondMax(new int[]{5}));
    }

    @Test
    void findSecondMaxIgnoreDuplicatesOfMax() {
        assertEquals(3, methods.findSecondMax(new int[]{5, 5, 3}));
    }

    @ParameterizedTest
    @CsvSource({
            "hello world, 2",
            "'hello  world', 2",
            "one, 1",
            "'', 0",
            "'      ', 0"
    })

    void countWordsCountsWords(String sentence, int expected) {
        assertEquals(expected, methods.countWords(sentence));
    }

    @Test
    void countWordsIgnoresLeadingSpaces() {
        assertEquals(2, methods.countWords("   hello world"));
    }

    @Test
    void countWordsThrowsOnNull() {
        assertThrows(NullPointerException.class, ()-> methods.countWords(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"+1 1234567890", "+7 9271234567", "+375 1234567890"})
    void isValidPhoneNumberAcceptsCorrectNumbers(String phone) {
        assertTrue(methods.isValidPhoneNumber(phone));
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345", "invalid", "+1 123456789", "1 1234567890", "+1234 12345678990", ""})
    void isValidPhoneNumberRejectsIncorrectNumbers(String phone) {
        assertFalse(methods.isValidPhoneNumber(phone));
    }


}

