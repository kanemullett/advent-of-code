package challenges.aoc2026.day6.service;

import java.util.List;

import challenges.aoc2026.day6.model.InstructionManual;
import service.DaySolver;
import util.AdventUtils;

public class DaySixSolver implements DaySolver {
    private final List<String> inputLines = AdventUtils.parseInput(2026, 6);
    private final LightingService lightingService;

    public DaySixSolver(LightingService lightingService) {
        this.lightingService = lightingService;
    }

    @Override
    public String taskOne() {
        final InstructionManual manual = InstructionManual.of(inputLines);

        return String.valueOf(lightingService.findMiddleLightFromManual(manual));
    }

    @Override
    public String taskTwo() {
        return null;
    }
}
