package challenges.aoc2026.day4.function;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class InstructionCostCalculatorFunctionTest {
    private InstructionCostCalculatorFunction function;

    @BeforeEach
    void setUp() {
        function = new InstructionCostCalculatorFunction();
    }

    @ParameterizedTest
    @CsvSource({
        "rgbrgbrgbr, 3",
        "?rv, 2",
        "o??v???y, 5",
        "??bg?v??, 4",
        "??b?????, 1",
        "???, 1",
        "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r, 16"
    })
    void shouldCalculateCostOfInstructionFromBarcode(String barcode, Integer instructionCost) {
        // Given

        // When
        final Integer cost = function.applyAsInt(barcode);

        // Then
        assertEquals(instructionCost, cost);
    }
}
