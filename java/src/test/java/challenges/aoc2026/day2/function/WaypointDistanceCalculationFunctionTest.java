package challenges.aoc2026.day2.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class WaypointDistanceCalculationFunctionTest {
    private WaypointDistanceCalculationFunction function;

    @BeforeEach
    void setUp() {
        function = new WaypointDistanceCalculationFunction();
    }

    @ParameterizedTest
    @CsvSource({
        "r, o, 1",
        "o, b, 3",
        "b, b, 6",
        "b, v, 1",
        "v, b, 5"
    })
    void shouldCalculateDistanceBetweenWaypoints(String currentWaypoint, String nextWaypoint, Integer expectedDistance) {
        // When
        final Integer distance = function.apply(currentWaypoint, nextWaypoint);

        // Then
        assertEquals(expectedDistance, distance);
    }
}
