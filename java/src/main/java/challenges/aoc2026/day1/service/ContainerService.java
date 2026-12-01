package challenges.aoc2026.day1.service;

import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ContainerService {

    public ContainerService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateProductOfMostCommonIds(List<Integer> idList) {
        final List<Integer> sortedIds = idList.stream()
            .collect(Collectors.toMap(Function.identity(), id -> 1, Integer::sum)).entrySet().stream()
                .sorted(Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Entry::getKey)
                .toList();

        return sortedIds.get(0) * sortedIds.get(1) * sortedIds.get(2);
    }
}
