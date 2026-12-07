package challenges.aoc2026.day5.model;

import challenges.aoc2026.day5.function.AbstractButtonFunction;

public interface MicrowaveButton {

    AbstractButtonFunction getFunction();

    static MicrowaveButton of(String buttonString) {
        if (buttonString.matches("\\[\\d\\]")) {
            return AppendDigitButton.of(buttonString);
        }
        if (buttonString.matches("\\[\\*\\d\\]")) {
            return MultiplicationButton.of(buttonString);
        }
        if (buttonString.matches("\\[/\\d\\]")) {
            return DivisionButton.of(buttonString);
        }
        if (buttonString.matches("\\[\\d->\\d\\]")) {
            return SubstitutionButton.of(buttonString);
        }
        if (buttonString.equals("[oct]")) {
            return OctalButton.of();
        }
        if (buttonString.equals("[bksp]")) {
            return BackspaceButton.of();
        }
        throw new IllegalArgumentException("Unknown button: " + buttonString);
    }
}
