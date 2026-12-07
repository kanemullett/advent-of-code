package challenges.aoc2026.day5.service;

import java.util.List;

import challenges.aoc2026.day5.model.Microwave;
import service.DaySolver;
import util.AdventUtils;

public class DayFiveSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 5);
    private final MicrowaveService microwaveService;

    public DayFiveSolver(MicrowaveService microwaveService) {
        this.microwaveService = microwaveService;
    }

    @Override
    public String taskOne() {
        final Microwave microwave = Microwave.of(inputLines.get(0));

        return String.valueOf(microwaveService.calculateTotalOfReachableNumbers(microwave, 3, null));
    }

    @Override
    public String taskTwo() {
        final Microwave microwave = Microwave.of(inputLines.get(0));

        return String.valueOf(microwaveService.calculateTotalOfReachableNumbers(microwave, null, 4));
    }
}
