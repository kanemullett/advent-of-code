package challenges.aoc2026.day3.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import model.CoordinatePair;

public class ForestTest {

    @Test
    void shouldBuildForestFromMapLines() {
        // Given
        final List<String> mapLines = List.of(
            "#...#",
            ".....",
            "..#.#",
            ".....",
            "#.#.#"
        );

        // When
        final Forest forest = Forest.of(mapLines);

        // Then
        assertEquals(7, forest.getTrees().size());

        assertTree(CoordinatePair.of(0, 0), forest.getTrees().get(0));
        assertTree(CoordinatePair.of(4, 0), forest.getTrees().get(1));
        assertTree(CoordinatePair.of(2, 2), forest.getTrees().get(2));
        assertTree(CoordinatePair.of(4, 2), forest.getTrees().get(3));
        assertTree(CoordinatePair.of(0, 4), forest.getTrees().get(4));
        assertTree(CoordinatePair.of(2, 4), forest.getTrees().get(5));
        assertTree(CoordinatePair.of(4, 4), forest.getTrees().get(6));
    }

    private static void assertTree(CoordinatePair expectedPosition, Tree actual) {
        assertEquals(expectedPosition.getXCoordinate(), actual.getPosition().getXCoordinate());
        assertEquals(expectedPosition.getYCoordinate(), actual.getPosition().getYCoordinate());
    }
}
