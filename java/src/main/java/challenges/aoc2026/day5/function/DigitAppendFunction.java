package challenges.aoc2026.day5.function;

public class DigitAppendFunction extends AbstractButtonFunction {
    private String digit;

    public DigitAppendFunction(String digit) {
        this.digit = digit;
    }

    public String apply(String currentDisplay) {
        if (currentDisplay.equals("0")) {
            return digit;
        }
        return currentDisplay + digit;
    }
}
