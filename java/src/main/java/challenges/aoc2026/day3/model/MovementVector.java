package challenges.aoc2026.day3.model;

import org.immutables.value.Value.Immutable;

@Immutable
public interface MovementVector {

    Integer getXDistance();

    Integer getYDistance();

    static MovementVector of(Integer xDistance, Integer yDistance) {
        return ImmutableMovementVector.builder()
            .xDistance(xDistance)
            .yDistance(yDistance)
            .build();
    }
}
