package challenges.aoc2026.day5.model;

import org.immutables.value.Value.Immutable;

import challenges.aoc2026.day5.function.SubstitutionFunction;

@Immutable
public interface SubstitutionButton extends MicrowaveButton {

    static SubstitutionButton of(String buttonString) {
        return ImmutableSubstitutionButton.builder()
            .function(new SubstitutionFunction(buttonString.replaceAll("\\[(\\d)->(\\d)\\]", "$1"), buttonString.replaceAll("\\[(\\d)->(\\d)\\]", "$2")))
            .build();
    }
}
