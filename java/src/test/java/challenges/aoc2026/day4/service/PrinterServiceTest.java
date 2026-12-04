package challenges.aoc2026.day4.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PrinterServiceTest {
    private PrinterService printerService;
    
    @BeforeEach
    void setUp() {
        printerService = new PrinterService();
    }

    @Test
    void shouldCalculateTotalPrintingCost() {
        // Given
        final List<String> barcodes = List.of(
            "rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???"
        );

        // When
        final Integer totalCost = printerService.calculateTotalCost(barcodes);

        // Then
        assertEquals(16, totalCost);
    }
}
