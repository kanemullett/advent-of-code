package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class SubstitutionFunctionTest {
    
    @ParameterizedTest
    @CsvSource({
        "101, 1, 8, 808",
        "0, 0, 8, 8"
    })
    void shouldSubstituteValuesInDisplay(String currentDisplay, String originalValue, String substituteValue, String newDisplay) {
        // Given
        final SubstitutionFunction function = new SubstitutionFunction(originalValue, substituteValue);

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
