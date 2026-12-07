package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.MultiplicationFunction;

@Immutable
public interface MultiplicationButton extends MicrowaveButton {

    static MultiplicationButton of(String buttonString) {
        return ImmutableMultiplicationButton.builder()
            .function(new MultiplicationFunction(buttonString.replaceAll("\\[\\*(\\d)\\]", "$1")))
            .build();
    }
}
