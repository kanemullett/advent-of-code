package challenges.aoc2026.day2.service;

import java.util.List;

import service.DaySolver;
import util.AdventUtils;

public class DayTwoSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 2);
    private final WaypointService waypointService;

    public DayTwoSolver(WaypointService waypointService) {
        this.waypointService = waypointService;
    }

    @Override
    public String taskOne() {
        final List<String> program = List.of(inputLines.getFirst().split(""));

        return String.valueOf(waypointService.calculateTravelDistance(program));
    }

    @Override
    public String taskTwo() {
        final List<String> program = List.of(inputLines.getFirst().split(""));

        return String.valueOf(waypointService.calculateMaximumTravelDistance(program));
    }
}
