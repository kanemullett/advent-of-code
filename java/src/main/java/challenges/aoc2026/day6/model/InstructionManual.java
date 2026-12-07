package challenges.aoc2026.day6.model;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.immutables.value.Value.Immutable;

@Immutable
public interface InstructionManual {

    Map<Integer, List<Integer>> getInstructions();

    static InstructionManual of(List<String> manualLines) {
        return ImmutableInstructionManual.builder()
            .instructions(manualLines.stream()
                .collect(Collectors.toMap(manualLine -> Integer.parseInt(manualLine.split("-")[0]), manualLine -> Stream.of(manualLine.split("-")[1].split(","))
                    .map(Integer::parseInt)
                    .toList())))
            .build();
    }
}
