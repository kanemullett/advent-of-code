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

    @Test
    void shouldCalculatePrintingCostForBarcode() {
        // Given
        final String barcode = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r";

        // When
        final Integer cost = printerService.calculateCost(barcode);

        // Then
        assertEquals(16, cost);
    }
}
