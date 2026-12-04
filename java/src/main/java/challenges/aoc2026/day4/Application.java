package challenges.aoc2026.day4;

import challenges.aoc2026.day4.service.DayFourSolver;
import challenges.aoc2026.day4.service.PrinterService;
import service.TaskSolver;

public class Application {
    public static void main(String[] args) {
        final TaskSolver solver = new TaskSolver(new DayFourSolver(new PrinterService()));
        solver.solveTasks();
    }
}
