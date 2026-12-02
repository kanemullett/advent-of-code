package challenges.aoc2026.day2.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day2.function.WaypointDistanceCalculationFunction;

public class WaypointServiceTest {
    private WaypointService waypointService;

    private final WaypointDistanceCalculationFunction function = mock(WaypointDistanceCalculationFunction.class);

    @BeforeEach
    void setUp() {
        waypointService = new WaypointService(function);
    }

    @Test
    void shouldCalculateTravelDistance() {
        // Given
        final List<String> program = List.of("o", "b", "b", "v", "b");

        when(function.apply(anyString(), anyString()))
            .thenReturn(1, 3, 6, 1, 5);

        // When
        final Integer distance = waypointService.calculateTravelDistance(program);

        // Then
        verify(function, times(5)).apply(anyString(), anyString());
        
        verify(function).apply("r", "o");
        verify(function).apply("o", "b");
        verify(function).apply("b", "b");
        verify(function).apply("b", "v");
        verify(function).apply("v", "b");

        assertEquals(16, distance);
    }
}
