package challenges.aoc2026.day5;

import challenges.aoc2026.day5.service.DayFiveSolver;
import challenges.aoc2026.day5.service.MicrowaveService;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DayFiveSolver(new MicrowaveService()));
        solver.solveTasks();
    }
}
