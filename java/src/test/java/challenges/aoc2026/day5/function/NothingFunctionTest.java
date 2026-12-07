package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class NothingFunctionTest {

    @Test
    void shouldReturnOriginalValue() {
        // Given
        final NothingFunction function = new NothingFunction();

        // When
        final String changed = function.apply("23");

        // Then
        assertEquals("23", changed);
    }
}
