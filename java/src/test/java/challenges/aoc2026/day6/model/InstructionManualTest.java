package challenges.aoc2026.day6.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class InstructionManualTest {

    @Test
    void shouldBuildInstructionManualFromLines() {
        // Given
        final List<String> lines = List.of(
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
        );

        // When
        final InstructionManual manual = InstructionManual.of(lines);

        // Then
        assertEquals(List.of(8), manual.getInstructions().get(7));
        assertEquals(List.of(9, 8), manual.getInstructions().get(6));
        assertEquals(List.of(4, 6), manual.getInstructions().get(1));
        assertEquals(List.of(7, 6, 2), manual.getInstructions().get(5));
        assertEquals(List.of(2, 4), manual.getInstructions().get(9));
        assertEquals(List.of(1), manual.getInstructions().get(3));
        assertEquals(List.of(3), manual.getInstructions().get(8));
    }
}
