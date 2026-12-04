package challenges.aoc2026.day4.service;

import java.util.List;

import service.DaySolver;
import util.AdventUtils;

public class DayFourSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 4);
    private final PrinterService printerService;

    public DayFourSolver(PrinterService printerService) {
        this.printerService = printerService;
    }

    @Override
    public String taskOne() {
        return String.valueOf(printerService.calculateTotalCost(inputLines));
    }

    @Override
    public String taskTwo() {
        return String.valueOf(printerService.calculateCost(String.join("", inputLines)));
    }
}
