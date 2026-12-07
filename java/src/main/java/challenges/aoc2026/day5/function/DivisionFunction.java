package challenges.aoc2026.day5.function;

public class DivisionFunction extends AbstractButtonFunction {
    private String divisor;

    public DivisionFunction(String divisor) {
        this.divisor = divisor;
    }

    public String apply(String currentDisplay) {
        if (currentDisplay.equals("0")) {
            return currentDisplay;
        }
        return String.valueOf(Integer.parseInt(currentDisplay) / Integer.parseInt(divisor));
    }
}
