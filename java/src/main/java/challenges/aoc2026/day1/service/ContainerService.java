package challenges.aoc2026.day1.service;

import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ContainerService {

    public ContainerService() {
        // Empty constructor for dependency injection
    }

    public Integer calculateProductOfMostCommonIds(List<Integer> idList) {
        final List<Integer> sortedIds = sortIds(idList, true);

        return sortedIds.get(0) * sortedIds.get(1) * sortedIds.get(2);
    }

    public Integer calculateProductOfLeastCommonIds(List<Integer> idList) {
        final List<Integer> sortedIds = sortIds(idList, false);

        return sortedIds.get(0) * sortedIds.get(1) * sortedIds.get(2);
    }

    private List<Integer> sortIds(List<Integer> idList, boolean descending) {
        final Stream<Entry<Integer, Integer>> entries = idList.stream()
            .collect(Collectors.toMap(Function.identity(), id -> 1, Integer::sum)).entrySet().stream();

        Stream<Entry<Integer, Integer>> sorted;
        if (descending) {
            sorted = entries.sorted(Entry.<Integer, Integer>comparingByValue().reversed());
        } else {
            sorted = entries.sorted(Entry.<Integer, Integer>comparingByValue());
        }

        return sorted.map(Entry::getKey).toList();
    }
}
