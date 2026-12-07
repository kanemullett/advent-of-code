package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class OctalFunctionTest {

    @ParameterizedTest
    @CsvSource({
        "123, 173",
        "173, 255"
    })
    void shouldConvertDisplayToOctal(String currentDisplay, String newDisplay) {
        // Given
        final OctalFunction function = new OctalFunction();

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
