package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DigitAppendFunctionTest {

    @ParameterizedTest
    @CsvSource({
        "0, 3, 3",
        "3, 3, 33"
    })
    void shouldAppendCharacterToDisplay(String currentDisplay, String toAppend, String newDisplay) {
        // Given
        final DigitAppendFunction function = new DigitAppendFunction(toAppend);

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
