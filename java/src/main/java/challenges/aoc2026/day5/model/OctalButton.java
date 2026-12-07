package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.OctalFunction;

@Immutable
public interface OctalButton extends MicrowaveButton {

    static OctalButton of() {
        return ImmutableOctalButton.builder()
            .function(new OctalFunction())
            .build();
    }
}
