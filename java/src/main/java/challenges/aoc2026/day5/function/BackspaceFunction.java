package challenges.aoc2026.day5.function;

public class BackspaceFunction extends AbstractButtonFunction {

    public BackspaceFunction() {
        // Empty constructor for dependency injection
    }

    public String apply(String currentDisplay) {
        final String removed = currentDisplay.substring(0, currentDisplay.length() - 1);

        if (removed.isEmpty()) {
            return "0";
        }
        return removed;
    }
}
