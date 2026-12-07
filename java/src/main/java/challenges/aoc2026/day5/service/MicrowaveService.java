package challenges.aoc2026.day5.service;

import java.util.ArrayList;
import java.util.List;

import challenges.aoc2026.day5.model.Microwave;
import challenges.aoc2026.day5.model.MicrowaveButton;
import challenges.aoc2026.day5.model.NothingButton;

public class MicrowaveService {

    public MicrowaveService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateTotalOfThreePressReachableNumbers(Microwave microwave) {
        final List<MicrowaveButton> buttons = new ArrayList<>(microwave.getButtons());
        buttons.add(NothingButton.of());

        return buttons.stream()
            .map(button -> button.getFunction().apply("0"))
            .map(firstResult -> buttons.stream()
                .map(button -> button.getFunction().apply(firstResult))
                .toList())
            .flatMap(List::stream)
            .distinct()
            .map(secondResult -> buttons.stream()
                .map(button -> button.getFunction().apply(secondResult))
                .toList())
            .flatMap(List::stream)
            .distinct()
            .mapToInt(Integer::parseInt)
            .sum();
    }
}
