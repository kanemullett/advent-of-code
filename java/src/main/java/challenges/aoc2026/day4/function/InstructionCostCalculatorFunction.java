package challenges.aoc2026.day4.function;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class InstructionCostCalculatorFunction implements ToIntFunction<String> {

    @Override
    public int applyAsInt(String barcode) {
        return IntStream.rangeClosed(0, barcode.length())
            .mapToObj(index -> barcode.substring(0, index + 1))
            .map(substring -> fillBlanks(substring, barcode))
            .map(substring -> Map.entry(substring.length(), buildRegexFromSubstring(substring)))
            .filter(entry -> entry.getValue().matcher(barcode).matches())
            .map(Entry::getKey)
            .limit(1)
            .findFirst()
            .orElseThrow();
    }

    private Pattern buildRegexFromSubstring(String barcodeSubstring) {
        final List<String> parts = Stream.of(barcodeSubstring.split(""))
            .map(barcodeItem -> barcodeItem.equals("?") ? "." : String.format("[%s?]", barcodeItem))
            .toList();

        final String regexString = parts.size() == 1
            ? parts.get(0) + "+"
            : String.format("(%s)+%s",
                String.join("", parts),
                parts.subList(0, parts.size() - 1).reversed().stream()
                    .reduce("", (acc, p) -> "(" + p + acc + ")?"));
        
        return Pattern.compile(regexString);
    }

    private String fillBlanks(String substring, String barcode) {
        final int substringLength = substring.length();
        
        return IntStream.range(0, substringLength)
            .mapToObj(slot -> IntStream.iterate(slot, i -> i < barcode.length(), i -> i + substringLength)
                .mapToObj(barcode::charAt)
                .filter(c -> c != '?')
                .findFirst()
                .orElse('?'))
            .map(String::valueOf)
            .collect(Collectors.joining());
    }
}
