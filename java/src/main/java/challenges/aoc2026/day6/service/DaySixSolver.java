package challenges.aoc2026.day6.service;

import java.util.List;
import java.util.Map;

import challenges.aoc2026.day6.model.InstructionManual;
import model.CoordinatePair;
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
        final InstructionManual manual = InstructionManual.of(inputLines);
        final Map<Integer, CoordinatePair> knownCoordinates = Map.of(
            1, CoordinatePair.of(47, 30),
            2, CoordinatePair.of(29, 59),
            3, CoordinatePair.of(56, 35)
        );

        final CoordinatePair coordinates = lightingService.findCoordinatesOfSpecificLight(manual, knownCoordinates, 2026);

        return String.format("(%s, %s)", coordinates.getXCoordinate(), coordinates.getYCoordinate());
    }
}
