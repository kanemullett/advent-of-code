package challenges.aoc2026.day1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContainerServiceTest {
    private ContainerService containerService;

    @BeforeEach
    void setUp() {
        containerService = new ContainerService();
    }

    @Test
    void shouldCalculateProductOfMostCommonIds() {
        // Given
        final List<Integer> idList = List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76);

        // When
        final Integer idProduct = containerService.calculateProductOfThreeIds(idList, true);

        // Then
        assertEquals(186276, idProduct);
    }

    @Test
    void shouldCalculateProductOfLeastCommonIds() {
        // Given
        final List<Integer> idList = List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76);

        // When
        final Integer idProduct = containerService.calculateProductOfThreeIds(idList, false);

        // Then
        assertEquals(193050, idProduct);
    }
}
