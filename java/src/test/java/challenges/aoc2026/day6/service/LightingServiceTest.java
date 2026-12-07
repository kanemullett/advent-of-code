package challenges.aoc2026.day6.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day6.model.InstructionManual;

public class LightingServiceTest {
    private LightingService lightingService;

    @BeforeEach
    void setUp() {
        lightingService = new LightingService();
    }

    @Test
    void shouldFindMiddleIdFromManual() {
        // Given
        final InstructionManual manual = InstructionManual.of(List.of(
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
        ));

        // When
        final Integer middleId = lightingService.findMiddleLightFromManual(manual);

        // Then
        assertEquals(6, middleId);
    }
}
