package challenges.aoc2026.day6;

import challenges.aoc2026.day6.service.DaySixSolver;
import challenges.aoc2026.day6.service.LightingService;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DaySixSolver(new LightingService()));
        solver.solveTasks();
    }
}
