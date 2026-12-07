package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DivisionFunctionTest {

    @ParameterizedTest
    @CsvSource({
        "118, 7, 16",
        "16, 7, 2"
    })
    void shouldDivideExistingDisplay(String currentDisplay, String divisor, String newDisplay) {
        // Given
        final DivisionFunction function = new DivisionFunction(divisor);

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
