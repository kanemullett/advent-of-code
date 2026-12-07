package challenges.aoc2026.day6.model;

import java.util.List;

import org.immutables.value.Value.Immutable;

@Immutable
public interface Light {

    Integer getNumber();

    List<Integer> getAdjacent();

    static Light of(Integer number, List<Integer> adjacent) {
        return ImmutableLight.builder()
            .number(number)
            .adjacent(adjacent)
            .build();
    }
}
