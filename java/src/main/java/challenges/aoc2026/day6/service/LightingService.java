package challenges.aoc2026.day6.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import challenges.aoc2026.day6.model.ImmutableLight;
import challenges.aoc2026.day6.model.InstructionManual;
import challenges.aoc2026.day6.model.Light;
import challenges.aoc2026.day6.model.LightingSystem;
import model.CoordinatePair;
import model.MovementVector;

public class LightingService {

    public LightingService() {
        // Empty constructor for dependency injection
    }

    public Integer findMiddleLightFromManual(InstructionManual manual) {
        final LightingSystem system = LightingSystem.from(manual);

        List<Light> currentLayer = system.getLights().stream()
            .filter(light -> light.getAdjacent().size() < 4)
            .toList();

        final List<Light> eliminated = new ArrayList<>();

        while (currentLayer.size() > 1) {
            eliminated.addAll(currentLayer);
            currentLayer = findNextLayer(system, currentLayer, eliminated);
        }

        return currentLayer.getFirst().getNumber();
    }

    public CoordinatePair findCoordinatesOfSpecificLight(InstructionManual manual, Map<Integer, CoordinatePair> knownCoordinates, Integer lightNumber) {
        final LightingSystem system = LightingSystem.from(manual);

        final List<Light> corners = system.getLights().stream()
            .filter(light -> light.getAdjacent().size() == 2)
            .toList();

        final Light topLeft = ImmutableLight.copyOf(corners.get(0))
            .withPosition(CoordinatePair.of(0, 0));

        final List<Light> unplottedCorners = corners.stream()
            .filter(corner -> !corner.getNumber().equals(topLeft.getNumber()))
            .toList();

        final Light topRight = unplottedCorners.stream()
            .collect(Collectors.toMap(corner -> corner, corner -> findDistance(topLeft, corner, system)))
            .entrySet().stream()
                .sorted((a, b) -> a.getValue().compareTo(b.getValue()))
                .limit(1)
                .map(entry -> ImmutableLight.copyOf(entry.getKey())
                    .withPosition(CoordinatePair.of(entry.getValue(), 0)))
                .findFirst()
                .orElseThrow();

        final List<Integer> knownNumbers = knownCoordinates.keySet().stream()
            .sorted()
            .toList();

        final List<Light> withFakeCoordinates = Stream.concat(knownNumbers.stream(), Stream.of(lightNumber))
            .map(number -> getLightFromSystem(system, number))
            .map(light -> (Light) ImmutableLight.copyOf(light)
                .withPosition(findCoordinate(
                    findDistance(topLeft, light, system),
                    findDistance(topRight, light, system),
                    topRight.getPosition().getXCoordinate())))
            .sorted((a, b) -> a.getNumber().compareTo(b.getNumber()))
            .toList();

        final List<Light> real = knownNumbers.stream()
            .map(number -> getLightFromSystem(system, number))
            .map(light -> (Light) ImmutableLight.copyOf(light)
                .withPosition(knownCoordinates.get(light.getNumber())))
            .sorted((a, b) -> a.getNumber().compareTo(b.getNumber()))
            .toList();

        // Calculate real and fake vectors for 1->2 and 1->3
        final MovementVector fake1To2 = calculateVector(withFakeCoordinates.get(0), withFakeCoordinates.get(1));
        final MovementVector real1To2 = calculateVector(real.get(0), real.get(1));

        final MovementVector fake1To3 = calculateVector(withFakeCoordinates.get(0), withFakeCoordinates.get(2));
        final MovementVector real1To3 = calculateVector(real.get(0), real.get(2));

        // Rotate until all real and fake vectors are equal
        final Integer rotationIndex = findRotation(fake1To2, real1To2, fake1To3, real1To3);

        // Apply rotation and translation formula to fake 2026
        return rotateAndTranslate(withFakeCoordinates.get(0), real.get(0), rotationIndex, withFakeCoordinates.get(3));
    }

    private List<Light> findNextLayer(LightingSystem system, List<Light> lastLayer, List<Light> eliminated) {
        return lastLayer.stream()
            .map(Light::getAdjacent)
            .flatMap(List::stream)
            .distinct()
            .filter(lightNumber -> !eliminated.stream()
                .map(Light::getNumber)
                .toList().contains(lightNumber))
            .map(lightNumber -> system.getLights().stream()
                .filter(light -> light.getNumber().equals(lightNumber))
                .findFirst()
                .orElseThrow())
            .toList();
    }

    private Integer findDistance(Light start, Light end, LightingSystem system) {
        if (start.getNumber().equals(end.getNumber())) {
            return 0;
        }

        return findDistance(List.of(start), end, system);
    }

    private int findDistance(List<Light> lights, Light end, LightingSystem system) {
        final List<Integer> adjacent = lights.stream()
            .map(Light::getAdjacent)
            .flatMap(List::stream)
            .distinct()
            .toList();

        if (adjacent.contains(end.getNumber())) {
            return 1;
        }

        final List<Light> nextStep = system.getLights().stream()
            .filter(light -> adjacent.contains(light.getNumber()))
            .toList();
        return 1 + findDistance(nextStep, end, system);
    }

    private CoordinatePair findCoordinate(Integer topLeftDistance, Integer topRightDistance, Integer gridWidth) {
        return CoordinatePair.of(
            (topLeftDistance - topRightDistance + gridWidth) / 2,
            topLeftDistance - ((topLeftDistance - topRightDistance + gridWidth) / 2)
        );
    }

    private Light getLightFromSystem(LightingSystem system, Integer lightNumber) {
        return system.getLights().stream()
            .filter(light -> light.getNumber().equals(lightNumber))
            .findFirst()
            .orElseThrow();
    }

    private MovementVector calculateVector(Light start, Light end) {
        return MovementVector.of(end.getPosition().getXCoordinate() - start.getPosition().getXCoordinate(),
            end.getPosition().getYCoordinate() - start.getPosition().getYCoordinate());
    }

    private Integer findRotation(
            MovementVector fakeVector1,
            MovementVector realVector1,
            MovementVector fakeVector2,
            MovementVector realVector2) {
        
        return IntStream.range(0, 8)
            .filter(rotationIndex -> getRotationVectors(fakeVector1).get(rotationIndex).equals(realVector1) 
                && getRotationVectors(fakeVector2).get(rotationIndex).equals(realVector2))
            .findFirst()
            .orElseThrow();
    }

    private List<MovementVector> getRotationVectors(MovementVector vector) {
        return List.of(
            MovementVector.of(vector.getXDistance(), vector.getYDistance()),
            MovementVector.of(-vector.getXDistance(), vector.getYDistance()),
            MovementVector.of(vector.getXDistance(), -vector.getYDistance()),
            MovementVector.of(-vector.getXDistance(), -vector.getYDistance()),
            MovementVector.of(vector.getYDistance(), vector.getXDistance()),
            MovementVector.of(-vector.getYDistance(), vector.getXDistance()),
            MovementVector.of(vector.getYDistance(), -vector.getXDistance()),
            MovementVector.of(-vector.getYDistance(), -vector.getXDistance())
        );
    }

    private CoordinatePair rotateAndTranslate(Light fakeLight, Light realLight, Integer rotationIndex, Light toMove) {
        final MovementVector offset = calculateVector(fakeLight, toMove);

        final MovementVector rotated = getRotationVectors(offset).get(rotationIndex);

        return CoordinatePair.of(
            realLight.getPosition().getXCoordinate() + rotated.getXDistance(),
            realLight.getPosition().getYCoordinate() + rotated.getYDistance());
        }
}
