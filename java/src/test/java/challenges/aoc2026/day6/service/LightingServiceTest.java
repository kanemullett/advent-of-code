package challenges.aoc2026.day6.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import challenges.aoc2026.day6.model.InstructionManual;
import model.CoordinatePair;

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

    @Test
    void shouldFindCoordinatesOfSpecificLight() {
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

        final Map<Integer, CoordinatePair> knownCoordinates = Map.of(
            1, CoordinatePair.of(11, 20),
            2, CoordinatePair.of(10, 22),
            3, CoordinatePair.of(12, 20)
        );

        // When
        final CoordinatePair coordinates = lightingService.findCoordinatesOfSpecificLight(manual, knownCoordinates, 7);

        // Then
        assertEquals(12, coordinates.getXCoordinate());
        assertEquals(22, coordinates.getYCoordinate());
    }
}
