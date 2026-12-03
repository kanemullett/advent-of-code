package challenges.aoc2026.day3.service;

import java.util.List;

import challenges.aoc2026.day3.model.Forest;
import service.DaySolver;
import util.AdventUtils;

public class DayThreeSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 3);
    private final ForestService forestService;

    public DayThreeSolver(ForestService forestService) {
        this.forestService = forestService;
    }

    @Override
    public String taskOne() {
        final Forest forest = Forest.of(inputLines);

        return String.valueOf(forestService.countSquares(forest, false));
    }

    @Override
    public String taskTwo() {
        final Forest forest = Forest.of(inputLines);

        return String.valueOf(forestService.countSquares(forest, true));
    }
}
