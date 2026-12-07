package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.DigitAppendFunction;

@Immutable
public interface AppendDigitButton extends MicrowaveButton {

    static AppendDigitButton of(String buttonString) {
        return ImmutableAppendDigitButton.builder()
            .function(new DigitAppendFunction(buttonString.replaceAll("\\[(\\d)\\]", "$1")))
            .build();
    } 
}
