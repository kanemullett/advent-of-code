package challenges.aoc2026.day3.service;

import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

import challenges.aoc2026.day3.model.Forest;
import challenges.aoc2026.day3.model.Tree;
import model.CoordinatePair;

public class ForestService {

    public ForestService() {
        // Empty constructor for dependency injection
    }

    public Integer countSquares(Forest forest) {
        return forest.getTrees().stream()
            .collect(Collectors.toMap(Function.identity(), tree -> getOppositeCorners(forest, tree)))
            .entrySet().stream()
            .filter(entry -> !entry.getValue().isEmpty())
            .map(entry -> validateSquares(forest, entry))
            .flatMap(List::stream)
            .filter(valid -> valid)
            .toList().size();
    }

    private List<Tree> getOppositeCorners(Forest forest, Tree topLeft) {
        return forest.getTrees().stream()
            .filter(tree -> !tree.equals(topLeft))
            .filter(tree -> tree.getPosition().getXCoordinate() > topLeft.getPosition().getXCoordinate() || tree.getPosition().getYCoordinate() > topLeft.getPosition().getYCoordinate())
            .filter(tree -> calculateGradient(topLeft.getPosition(), tree.getPosition()) == 1.0)
            .toList();
    }

    private float calculateGradient(CoordinatePair firstCoordinatePair, CoordinatePair secondCoordinatePair) {
        return ((float) firstCoordinatePair.getYCoordinate() - secondCoordinatePair.getYCoordinate()) / (firstCoordinatePair.getXCoordinate() - secondCoordinatePair.getXCoordinate());
    }

    private List<Boolean> validateSquares(Forest forest, Entry<Tree, List<Tree>> cornerEntry) {
        return cornerEntry.getValue().stream()
            .map(bottomRight -> forest.getTrees().stream()
                .filter(tree -> (tree.getPosition().getXCoordinate().equals(cornerEntry.getKey().getPosition().getXCoordinate()) && tree.getPosition().getYCoordinate().equals(bottomRight.getPosition().getYCoordinate()))
                    || tree.getPosition().getXCoordinate().equals(bottomRight.getPosition().getXCoordinate()) && tree.getPosition().getYCoordinate().equals(cornerEntry.getKey().getPosition().getYCoordinate()))
                .toList().size() == 2)
            .toList();
    }
}
