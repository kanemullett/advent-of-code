package challenges.aoc2026.day1.service;

import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ContainerService {

    public ContainerService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateProductOfThreeIds(List<Integer> idList, boolean maximumOccurences) {
        return idList.stream()
            .collect(Collectors.toMap(Function.identity(), id -> 1, Integer::sum)).entrySet().stream()
                .sorted(maximumOccurences ? Entry.<Integer, Integer>comparingByValue().reversed() : Entry.<Integer, Integer>comparingByValue())
                .map(Entry::getKey)
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }
}
