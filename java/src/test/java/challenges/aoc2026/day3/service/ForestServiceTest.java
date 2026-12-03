package challenges.aoc2026.day3.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day3.model.Forest;

public class ForestServiceTest {
    private ForestService forestService;

    @BeforeEach
    void setUp() {
        forestService = new ForestService();
    }

    @Test
    void shouldCountSquaresInForestWithNoRotation() {
        // Given
        final Forest forest = Forest.of(
            List.of(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####"
            )
        );

        // When
        final Integer squareCount = forestService.countSquares(forest, false);

        // Then
        assertEquals(30, squareCount);
    }

    @Test
    void shouldCountSquaresInForestWithRotation() {
        // Given
        final Forest forest = Forest.of(
            List.of(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######"
            )
        );

        // When
        final Integer squareCount = forestService.countSquares(forest, true);

        // Then
        assertEquals(196, squareCount);
    }
}
