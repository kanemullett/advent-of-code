package challenges.aoc2026.day2.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import challenges.aoc2026.day2.function.WaypointDistanceCalculationFunction;

public class WaypointService {
    private final WaypointDistanceCalculationFunction waypointDistanceCalculationFunction;

    public WaypointService(WaypointDistanceCalculationFunction waypointDistanceCalculationFunction) {
        this.waypointDistanceCalculationFunction = waypointDistanceCalculationFunction;
    }

    public Integer calculateTravelDistance(List<String> program) {
        return IntStream.range(0, program.size())
            .map(index -> waypointDistanceCalculationFunction.apply(index == 0 ? "r" : program.get(index - 1), program.get(index)))
            .sum();
    }

    public Integer calculateMaximumTravelDistance(List<String> program) {
        final List<String> remaining = new ArrayList<>(program);

        final List<String> ordered = Stream.iterate("r", current -> {
                final String next = remaining.stream()
                    .max(Comparator.comparingInt(candidate -> waypointDistanceCalculationFunction.apply(current, candidate)))
                    .get();
                remaining.remove(next);
                return next;
            })
            .limit(program.size())
            .toList();

        return calculateTravelDistance(ordered);
    }
}
