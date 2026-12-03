package challenges.aoc2026.day3;

import challenges.aoc2026.day3.service.DayThreeSolver;
import challenges.aoc2026.day3.service.ForestService;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DayThreeSolver(new ForestService()));
        solver.solveTasks();
    }
}
