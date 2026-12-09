package challenges.aoc2026.day6.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;

import org.immutables.value.Value.Immutable;

@Immutable
public interface LightingSystem {

    List<Light> getLights();

    static LightingSystem from(InstructionManual instructionManual) {

        final Map<Integer, List<Integer>> instructions = instructionManual.getInstructions();
        
        return ImmutableLightingSystem.builder()
            .lights(instructions.entrySet().stream()
                .flatMap(entry -> Stream.concat(Stream.of(entry.getKey()), entry.getValue().stream()))
                .distinct()
                .map(lightNumber -> Light.of(lightNumber, getAdjacent(lightNumber, instructions)))
                .toList())
            .build();
    }

    private static List<Integer> findIdsByValue(Map<Integer, List<Integer>> instructions, Integer value) {
        return instructions.entrySet().stream()
            .filter(instruction -> instruction.getValue().contains(value))
            .map(Entry::getKey)
            .toList();
    }

    private static List<Integer> getAdjacent(Integer number, Map<Integer, List<Integer>> instructions) {
        List<Integer> adjacent = new ArrayList<>(findIdsByValue(instructions, number));

        if (instructions.containsKey(number)) {
            adjacent.addAll(instructions.get(number));
        }

        return adjacent.stream()
            .distinct()
            .toList();
    }
}
