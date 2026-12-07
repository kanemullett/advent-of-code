package challenges.aoc2026.day5.function;

public class SubstitutionFunction extends AbstractButtonFunction {
    private String originalValue;
    private String substituteValue;

    public SubstitutionFunction(String originalValue, String substituteValue) {
        this.originalValue = originalValue;
        this.substituteValue = substituteValue;
    }

    public String apply(String currentDisplay) {
        return currentDisplay.replace(originalValue, substituteValue);
    }
}
