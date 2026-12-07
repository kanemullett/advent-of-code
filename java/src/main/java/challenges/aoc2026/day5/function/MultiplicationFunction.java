package challenges.aoc2026.day5.function;

public class MultiplicationFunction extends AbstractButtonFunction {
    private String multiplier;

    public MultiplicationFunction(String multiplier) {
        this.multiplier = multiplier;
    }

    public String apply(String currentDisplay) {
        if (currentDisplay.equals("0")) {
            return currentDisplay;
        }
        return String.valueOf(Integer.parseInt(currentDisplay) * Integer.parseInt(multiplier));
    }
}
