package challenges.aoc2026.day1;

import challenges.aoc2026.day1.service.ContainerService;
import challenges.aoc2026.day1.service.DayOneSolver;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DayOneSolver(new ContainerService()));
        solver.solveTasks();
    }
}
