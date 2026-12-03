package challenges.aoc2026.day3.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TreeTest {

    @Test
    void shouldBuildTreeFromCoordinates() {
        // When
        final Tree tree = Tree.of(1, 2);

        // Then
        assertEquals(1, tree.getPosition().getXCoordinate());
        assertEquals(2, tree.getPosition().getYCoordinate());
    }
}
