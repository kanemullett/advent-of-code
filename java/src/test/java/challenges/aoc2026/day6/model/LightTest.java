package challenges.aoc2026.day6.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LightTest {

    @Test
    void shouldBuildLight() {
        // When
        final Light light = Light.of(1, List.of(4, 6, 3));

        // Then
        assertEquals(1, light.getNumber());
        assertEquals(List.of(4, 6, 3), light.getAdjacent());
    }
}
