package challenges.aoc2026.day2;

import challenges.aoc2026.day2.function.WaypointDistanceCalculationFunction;
import challenges.aoc2026.day2.service.DayTwoSolver;
import challenges.aoc2026.day2.service.WaypointService;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DayTwoSolver(new WaypointService(new WaypointDistanceCalculationFunction())));
        solver.solveTasks();
    }
}
