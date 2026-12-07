package challenges.aoc2026.day5.model;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MicrowaveButtonTest {

    @ParameterizedTest
    @CsvSource({
        "[7], challenges.aoc2026.day5.model.AppendDigitButton",
        "[*7], challenges.aoc2026.day5.model.MultiplicationButton",
        "[/7], challenges.aoc2026.day5.model.DivisionButton",
        "[7->9], challenges.aoc2026.day5.model.SubstitutionButton",
        "[oct], challenges.aoc2026.day5.model.OctalButton",
        "[bksp], challenges.aoc2026.day5.model.BackspaceButton"
    })
    void shouldAssignCorrectButton(String buttonString, Class<?> buttonClass) {
        // When
        final MicrowaveButton button = MicrowaveButton.of(buttonString);

        // Then
        assertInstanceOf(buttonClass, button);
    }
}
