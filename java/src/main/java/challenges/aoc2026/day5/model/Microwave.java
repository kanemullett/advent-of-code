package challenges.aoc2026.day5.model;

import java.util.List;
import java.util.stream.Stream;

import org.immutables.value.Value.Immutable;

@Immutable
public interface Microwave {

    List<MicrowaveButton> getButtons();

    static Microwave of(String microwaveString) {
        return ImmutableMicrowave.builder()
            .buttons(Stream.of(microwaveString.split(" "))
                .map(MicrowaveButton::of)
                .toList())
            .build();
    }
}
