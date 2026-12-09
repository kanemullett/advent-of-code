package challenges.aoc2026.day6.model;

import java.util.List;

import org.immutables.value.Value.Immutable;

import jakarta.annotation.Nullable;
import model.CoordinatePair;

@Immutable
public interface Light {

    Integer getNumber();

    List<Integer> getAdjacent();

    @Nullable
    CoordinatePair getPosition();

    static Light of(Integer number, List<Integer> adjacent) {
        return ImmutableLight.builder()
            .number(number)
            .adjacent(adjacent)
            .build();
    }
}
