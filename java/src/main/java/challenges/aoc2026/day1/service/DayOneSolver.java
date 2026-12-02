package challenges.aoc2026.day1.service;

import java.util.List;

import service.DaySolver;
import util.AdventUtils;

public class DayOneSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 1);
    private final ContainerService containerService;

    public DayOneSolver(ContainerService containerService) {
        this.containerService = containerService;
    }

    @Override
    public String taskOne() {
        final List<Integer> idList = inputLines.stream()
            .map(Integer::parseInt)
            .toList();

        return String.valueOf(containerService.calculateProductOfThreeIds(idList, true));
    }

    @Override
    public String taskTwo() {
        final List<Integer> idList = inputLines.stream()
            .map(Integer::parseInt)
            .toList();

        return String.valueOf(containerService.calculateProductOfThreeIds(idList, false));
    }
}
