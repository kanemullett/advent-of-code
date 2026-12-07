package challenges.aoc2026.day5.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import challenges.aoc2026.day5.model.Microwave;
import challenges.aoc2026.day5.model.MicrowaveButton;
import challenges.aoc2026.day5.model.NothingButton;
import jakarta.annotation.Nullable;

public class MicrowaveService {

    public MicrowaveService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateTotalOfReachableNumbers(
            Microwave microwave,
            @Nullable Integer buttonLimit,
            @Nullable Integer displayLimit) {
        final List<MicrowaveButton> buttons = new ArrayList<>(microwave.getButtons());
        buttons.add(NothingButton.of());

        Stream<String> displays = buttons.stream()
            .map(button -> button.getFunction().apply("0"));

        if (buttonLimit != null) {
            displays = processDisplaysWithButtonLimit(displays, buttons, buttonLimit);
        } else if (displayLimit != null) {
            displays = processDisplaysWithDisplayLimit(displays, buttons, displayLimit);
        } else {
            throw new IllegalArgumentException("Either buttonLimit or displayLimit must be provided");
        }

        return displays.mapToInt(Integer::parseInt).sum();
    }

    private Stream<String> processDisplaysWithButtonLimit(
            Stream<String> displays,
            List<MicrowaveButton> buttons,
            Integer buttonLimit) {
        for (int i = 0; i < buttonLimit - 1; i++) {
            displays = displays.map(firstResult -> buttons.stream()
                .map(button -> button.getFunction().apply(firstResult))
                .toList())
            .flatMap(List::stream)
            .distinct();
        }

        return displays;
    }

    private Stream<String> processDisplaysWithDisplayLimit(
            Stream<String> displays,
            List<MicrowaveButton> buttons,
            Integer displayLimit) {

        Set<String> current = displays.collect(Collectors.toSet());
        while (true) {
            Set<String> next = current.stream()
                .flatMap(display -> buttons.stream()
                    .map(button -> button.getFunction().apply(display))
                    .map(result -> result.length() > displayLimit ? display : result))
                .collect(Collectors.toSet());

            if (next.equals(current)) {
                break;
            }
            current = next;
        }

        return current.stream();
    }
}
