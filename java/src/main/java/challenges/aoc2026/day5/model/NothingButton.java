package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.NothingFunction;

@Immutable
public interface NothingButton extends MicrowaveButton {

    static NothingButton of() {
        return ImmutableNothingButton.builder()
            .function(new NothingFunction())
            .build();
    }
}
