package challenges.aoc2026.day3.model;

import java.util.List;
import java.util.stream.IntStream;

import org.immutables.value.Value.Immutable;

@Immutable
public interface Forest {

    List<Tree> getTrees();

    static Forest of(List<String> mapLines) {
        final List<String[]> split = mapLines.stream()
            .map(line -> line.split(""))
            .toList();

        final List<Tree> trees = IntStream.range(0, split.size())
            .mapToObj(yCoordinate -> IntStream.range(0, split.getFirst().length)
                .filter(xCoordinate -> split.get(yCoordinate)[xCoordinate].equals("#"))
                .mapToObj(xCoordinate -> Tree.of(xCoordinate, yCoordinate))
                .toList())
            .flatMap(List::stream)
            .toList();

        return ImmutableForest.builder()
            .trees(trees)
            .build();
    }
}
