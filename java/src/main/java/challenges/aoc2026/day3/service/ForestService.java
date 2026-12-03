package challenges.aoc2026.day3.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import challenges.aoc2026.day3.model.Forest;
import challenges.aoc2026.day3.model.MovementVector;
import challenges.aoc2026.day3.model.Tree;

public class ForestService {

    public ForestService() {
        // Empty constructor for dependency injection
    }

    public Integer countSquares(Forest forest, boolean allowRotation) {
        return forest.getTrees().stream()
            .map(tree -> findSquares(forest, tree, allowRotation))
            .flatMap(List::stream)
            .toList().size();
    }

    private List<List<Tree>> findSquares(Forest forest, Tree topLeft, boolean allowRotation) {
        return forest.getTrees().stream()
            .filter(tree -> !tree.equals(topLeft))
            .filter(topRight -> {
                final MovementVector vector = findVector(topLeft, topRight);
                if (!allowRotation && !(vector.getXDistance() == 0 || vector.getYDistance() == 0)) {
                    return false;
                }
                return vector.getXDistance() > 0 && vector.getYDistance() >= 0;
            })
            .map(topRight -> {
                final List<Tree> corners = new ArrayList<Tree>(List.of(topLeft, topRight));
                final MovementVector originalVector = findVector(topLeft, topRight);
                Tree currentCorner = topRight;
                MovementVector rotated = rotate(originalVector);
                for (int i = 0; i < 2; i++) {
                    Optional<Tree> nextCorner = findNext(forest, currentCorner, rotated);
                    if (nextCorner.isEmpty()) {
                        return List.<Tree>of();
                    }
                    
                    currentCorner = nextCorner.get();
                    corners.add(currentCorner);
                    rotated = rotate(rotated);
                }
                return corners;
            })
            .filter(cornerList -> !cornerList.isEmpty())
            .toList();
    }

    private MovementVector findVector(Tree topLeft, Tree topRight) {
        return MovementVector.of(topRight.getPosition().getXCoordinate() - topLeft.getPosition().getXCoordinate(), topRight.getPosition().getYCoordinate() - topLeft.getPosition().getYCoordinate());
    }

    private MovementVector rotate(MovementVector vector) {
        return MovementVector.of(-vector.getYDistance(), vector.getXDistance());
    }

    private Optional<Tree> findNext(Forest forest, Tree current, MovementVector vector) {
        return forest.getTrees().stream()
            .filter(tree -> tree.getPosition().getXCoordinate() == current.getPosition().getXCoordinate() + vector.getXDistance() 
                && tree.getPosition().getYCoordinate() == current.getPosition().getYCoordinate() + vector.getYDistance())
            .findFirst();
    }
}
