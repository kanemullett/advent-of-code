package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MultiplicationFunctionTest {

    @ParameterizedTest
    @CsvSource({
        "0, 11, 0",
        "123, 11, 1353"
    })
    void shouldMultiplyExistingDisplay(String currentDisplay, String multiplier, String newDisplay) {
        // Given
        final MultiplicationFunction function = new MultiplicationFunction(multiplier);

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
