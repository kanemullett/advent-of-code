package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.BackspaceFunction;

@Immutable
public interface BackspaceButton extends MicrowaveButton {

    static BackspaceButton of() {
        return ImmutableBackspaceButton.builder()
            .function(new BackspaceFunction())
            .build();
    }
}
