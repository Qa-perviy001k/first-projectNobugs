package practice_11;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ValidateLengthTest extends StringProcessorTest {
    /**
     * Тесты на валидацию длины
     *  позитивные сценарии
     *    "abba", 3 -> "abba"
     *    "abba", 4 -> "abba"
     *    негативный сценарий
     *    "abba", 5 -> IllegalArgumentException
     *    угловые сценарии
     *    "abba", 0 -> "abba"
     *    "", 0 -> ""
     *    "hello", -1 -> IllegalArgumentException
     */

    public static Stream<Arguments> stringValidationPositiveCases() {
        return Stream.of(
                Arguments.of("abba", 3),
                Arguments.of("abba", 4),
                Arguments.of("abba", 0),
                Arguments.of("", 0));

    }

    @ParameterizedTest
    @MethodSource("stringValidationPositiveCases")
    public void userCanValidateStringWithLengthMoreOrEqualToMinValue (String initialString, int minValue) {
        String expectedResult = stringProcessor.validateLength(initialString, minValue);

        assertEquals(expectedResult, initialString);

    }

    public static Stream<Arguments> stringValidationNegativeCases() {
        return Stream.of(
                Arguments.of("abba", 5),
                Arguments.of("hello", -1));
    }

    @ParameterizedTest
    @MethodSource("stringValidationNegativeCases")
    public void userCanNotValidateStringWithLengthLessThanMinValue (String initialString, int minValue) {
       assertThrows(IllegalArgumentException.class, () -> {
           stringProcessor.validateLength(initialString, minValue);
       }, "Validation of String with length less than minValue should lead to IllegalArgumentException");
    }
}
