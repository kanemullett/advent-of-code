package challenges.aoc2026.day4.service;

import java.util.List;

import challenges.aoc2026.day4.function.InstructionCostCalculatorFunction;

public class PrinterService {

    public PrinterService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateTotalCost(List<String> barcodes) {
        return barcodes.stream()
            .mapToInt(new InstructionCostCalculatorFunction())
            .sum();
    }

    public Integer calculateCost(String barcode) {
        return calculateTotalCost(List.of(barcode));
    }
}
