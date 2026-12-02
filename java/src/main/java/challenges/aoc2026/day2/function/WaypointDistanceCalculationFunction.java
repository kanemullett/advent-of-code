package challenges.aoc2026.day2.function;

import java.util.Map;
import java.util.function.BiFunction;

public class WaypointDistanceCalculationFunction implements BiFunction<String, String, Integer> {

    private static final Map<String, Integer> WAYPOINT_POSITIONS = Map.of(
        "r", 1,
        "o", 2,
        "y", 3,
        "g", 4,
        "b", 5,
        "v", 6
    );

    @Override
    public Integer apply(String currentWaypoint, String nextWaypoint) {
        final Integer distance = WAYPOINT_POSITIONS.get(nextWaypoint) - WAYPOINT_POSITIONS.get(currentWaypoint);

        if (distance <= 0) {
            return distance + 6;
        }

        return distance;
    }
}
