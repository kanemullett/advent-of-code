package challenges.aoc2026.day6.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LightingSystemTest {

    @Test
    void shouldBuildLightingSystemFromInstructions() {
        // Given
        final InstructionManual manual = InstructionManual.of(List.of(
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
        ));

        // When
        final LightingSystem system = LightingSystem.from(manual);

        // Then
        final List<Light> lights = system.getLights().stream()
            .sorted((a, b) -> a.getNumber().compareTo(b.getNumber()))
            .toList();

        assertEquals(9, lights.size());
        assertLight(1, List.of(3, 4, 6), lights.get(0));
        assertLight(2, List.of(5, 9), lights.get(1));
        assertLight(3, List.of(8, 1), lights.get(2));
        assertLight(4, List.of(1, 9), lights.get(3));
        assertLight(5, List.of(7, 6, 2), lights.get(4));
        assertLight(6, List.of(1, 5, 9, 8), lights.get(5));
        assertLight(7, List.of(5, 8), lights.get(6));
        assertLight(8, List.of(6, 7, 3), lights.get(7));
        assertLight(9, List.of(6, 2, 4), lights.get(8));
    }

    private static void assertLight(Integer expectedNumber, List<Integer> expectedAdjacent, Light actual) {
        assertEquals(expectedNumber, actual.getNumber());
        assertEquals(expectedAdjacent, actual.getAdjacent());
    }
}
