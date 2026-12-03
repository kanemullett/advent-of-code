package challenges.aoc2026.day2.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day2.function.WaypointDistanceCalculationFunction;

public class WaypointServiceTest {
    private WaypointService waypointService;

    private final WaypointDistanceCalculationFunction function = new WaypointDistanceCalculationFunction();

    @BeforeEach
    void setUp() {
        waypointService = new WaypointService(function);
    }

    @Test
    void shouldCalculateTravelDistance() {
        // Given
        final List<String> program = List.of("o", "b", "b", "v", "b");

        // When
        final Integer distance = waypointService.calculateTravelDistance(program);

        // Then
        assertEquals(16, distance);
    }

    @Test
    void shouldCalculateMaximumTravelDistance() {
        // Given
        final List<String> program = List.of("r", "y", "b", "r", "y", "b");

        // When
        final Integer distance = waypointService.calculateMaximumTravelDistance(program);

        // Then
        assertEquals(32, distance);
    }
}
