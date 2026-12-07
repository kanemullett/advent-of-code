package challenges.aoc2026.day5.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day5.model.Microwave;

public class MicrowaveServiceTest {
    private MicrowaveService microwaveService;

    @BeforeEach
    void setUp() {
        microwaveService = new MicrowaveService();
    }

    @Test
    void shouldCalculateTotalOfAllNumbersReachableWithinThreePresses() {
        // Given
        final Microwave microwave = Microwave.of("[9] [*9] [/2] [1->9] [oct] [bksp]");

        // When
        final Integer total = microwaveService.calculateTotalOfReachableNumbers(microwave, 3, null);

        // Then
        assertEquals(4268, total);
    }

    @Test
    void shouldCalculateTotalOfAllNumbersReachableWithFourDisplayLimit() {
        // Given
        final Microwave microwave = Microwave.of("[9] [*9] [/2] [1->9] [oct] [bksp]");

        // When
        final Integer total = microwaveService.calculateTotalOfReachableNumbers(microwave, null, 4);

        // Then
        assertEquals(35332647, total);
    }
}
