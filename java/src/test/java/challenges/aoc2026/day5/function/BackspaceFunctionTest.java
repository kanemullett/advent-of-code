package challenges.aoc2026.day5.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class BackspaceFunctionTest {

    @ParameterizedTest
    @CsvSource({
        "26, 2",
        "2, 0"
    })
    void shouldRemoveEndCharacterWithBackspace(String currentDisplay, String newDisplay) {
        // Given
        final BackspaceFunction function = new BackspaceFunction();

        // When
        final String changed = function.apply(currentDisplay);

        // Then
        assertEquals(newDisplay, changed);
    }
}
