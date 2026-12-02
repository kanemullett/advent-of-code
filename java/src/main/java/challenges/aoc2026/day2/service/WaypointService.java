package challenges.aoc2026.day2.service;

import java.util.List;
import java.util.stream.IntStream;

import challenges.aoc2026.day2.function.WaypointDistanceCalculationFunction;

public class WaypointService {
    private final WaypointDistanceCalculationFunction waypointDistanceCalculationFunction;

    public WaypointService(WaypointDistanceCalculationFunction waypointDistanceCalculationFunction) {
        this.waypointDistanceCalculationFunction = waypointDistanceCalculationFunction;
    }

    public Integer calculateTravelDistance(List<String> program) {
        return IntStream.range(0, program.size())
            .map(index -> {
                if (index == 0) {
                    return waypointDistanceCalculationFunction.apply("r", program.get(index));
                }
                return waypointDistanceCalculationFunction.apply(program.get(index - 1), program.get(index));
            })
            .sum();
    }
}
