package challenges.aoc2026.day5.function;

public class OctalFunction extends AbstractButtonFunction {
    
    public OctalFunction() {
        // Empty constructor for dependency injection
    }

    public String apply(String currentDisplay) {
        return Integer.toOctalString(Integer.parseInt(currentDisplay));
    }
}
