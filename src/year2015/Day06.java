package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day06 {

    private static final int GRID_LEN = 1000;

    enum Action {
        TURN_OFF, TURN_ON, TOGGLE
    }

    record Instruction(Action action, int startRow, int startCol, int endRow, int endCol) {}

    private static final List<Instruction> instructions = new ArrayList<>();
    private static int[][] grid;

    void main() {
        readFile();

        grid = new int[GRID_LEN][GRID_LEN];
        int part1Result = timeExecution(Day06::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        grid = new int[GRID_LEN][GRID_LEN];
        int part2Result = timeExecution(Day06::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        for (Instruction instruction : instructions) {
            executeInstruction1(instruction);
        }

        return calculateResult();
    }

    private static void executeInstruction1(Instruction instruction) {
        for (int i = instruction.startRow; i <= instruction.endRow; i++) {
            for (int j = instruction.startCol; j <= instruction.endCol; j++) {
                switch (instruction.action) {
                    case TURN_OFF -> grid[i][j] = 0;
                    case TURN_ON -> grid[i][j] = 1;
                    case TOGGLE -> grid[i][j] = 1 - grid[i][j];
                }
            }
        }
    }

    private static int calculateResult() {
        int result = 0;

        for (int[] row : grid) {
            for (int light : row) {
                result += light;
            }
        }

        return result;
    }

    private static int solvePart2() {
        for (Instruction instruction : instructions) {
            executeInstruction2(instruction);
        }

        return calculateResult();
    }

    private static void executeInstruction2(Instruction instruction) {
        for (int i = instruction.startRow; i <= instruction.endRow; i++) {
            for (int j = instruction.startCol; j <= instruction.endCol; j++) {
                switch (instruction.action) {
                    case TURN_OFF -> {
                        if (grid[i][j] > 0) {
                            grid[i][j]--;
                        }
                    }
                    case TURN_ON -> grid[i][j]++;
                    case TOGGLE -> grid[i][j] += 2;
                }
            }
        }
    }

    private static void treatInput(String line) {
        Action action;
        String lineRanges;

        if (line.contains("off")) {
            action = Action.TURN_OFF;
            lineRanges = line.split("turn off ")[1];
        } else if (line.contains("on")) {
            action = Action.TURN_ON;
            lineRanges = line.split("turn on ")[1];
        } else {
            action = Action.TOGGLE;
            lineRanges = line.split("toggle ")[1];
        }

        String[] spaceSplit = lineRanges.split(" ");
        String[] startRange = spaceSplit[0].split(",");
        String[] endRange = spaceSplit[2].split(",");

        instructions.add(new Instruction(action,
                Integer.parseInt(startRange[0]), Integer.parseInt(startRange[1]),
                Integer.parseInt(endRange[0]), Integer.parseInt(endRange[1])));
    }

    private static void readFile() {
        String filename = Day06.class.getCanonicalName().toLowerCase()
                .substring(4).replace(".d", "/d") + ".txt";
        File file = new File(System.getProperty("user.dir") + "/input/" + filename);

        try (Scanner myReader = new Scanner(file)) {
            while (myReader.hasNextLine()) {
                treatInput(myReader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred while trying to read " + filename);
        }
    }

    public static <T> T timeExecution(Supplier<T> task) {
        long startTime = System.nanoTime();

        try {
            return task.get();
        } finally {
            long durationNanos = System.nanoTime() - startTime;
            double durationMillis = durationNanos / 1_000_000.0;
            System.out.printf("Execution took: %.3f ms%n", durationMillis);
        }
    }

}
