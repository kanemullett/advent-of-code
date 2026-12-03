package challenges.aoc2026.day3.model;

import org.immutables.value.Value.Immutable;

import model.CoordinatePair;

@Immutable
public interface Tree {

    CoordinatePair getPosition();

    static Tree of(CoordinatePair position) {
        return ImmutableTree.builder()
            .position(position)
            .build();
    }

    static Tree of(Integer xCoordinate, Integer yCoordinate) {
        return ImmutableTree.builder()
            .position(CoordinatePair.of(xCoordinate, yCoordinate))
            .build();
    }
}
