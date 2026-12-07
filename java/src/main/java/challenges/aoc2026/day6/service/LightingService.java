package challenges.aoc2026.day6.service;

import java.util.ArrayList;
import java.util.List;

import challenges.aoc2026.day6.model.InstructionManual;
import challenges.aoc2026.day6.model.Light;
import challenges.aoc2026.day6.model.LightingSystem;

public class LightingService {

    public LightingService() {
        // Empty constructor for dependency injection
    }

    public Integer findMiddleLightFromManual(InstructionManual manual) {
        final LightingSystem system = LightingSystem.from(manual);

        List<Light> currentLayer = system.getLights().stream()
            .filter(light -> light.getAdjacent().size() < 4)
            .toList();

        final List<Light> eliminated = new ArrayList<>();

        while (currentLayer.size() > 1) {
            eliminated.addAll(currentLayer);
            currentLayer = findNextLayer(system, currentLayer, eliminated);
        }

        return currentLayer.getFirst().getNumber();
    }

    private List<Light> findNextLayer(LightingSystem system, List<Light> lastLayer, List<Light> eliminated) {
        return lastLayer.stream()
            .map(Light::getAdjacent)
            .flatMap(List::stream)
            .distinct()
            .filter(lightNumber -> !eliminated.stream()
                .map(Light::getNumber)
                .toList().contains(lightNumber))
            .map(lightNumber -> system.getLights().stream()
                .filter(light -> light.getNumber().equals(lightNumber))
                .findFirst()
                .orElseThrow())
            .toList();
    }
}
