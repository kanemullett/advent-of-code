package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.DivisionFunction;

@Immutable
public interface DivisionButton extends MicrowaveButton {

    static DivisionButton of(String buttonString) {
        return ImmutableDivisionButton.builder()
            .function(new DivisionFunction(buttonString.replaceAll("\\[/(\\d)\\]", "$1")))
            .build();
    }
}
