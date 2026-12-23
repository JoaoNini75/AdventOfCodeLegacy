package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day03 {

    record Coords2D(int row, int col) {}

    enum Direction {
        NORTH('^', -1, 0),
        SOUTH('v', 1, 0),
        EAST('>', 0, 1),
        WEST('<', 0, -1);

        public final char symbol;
        public final int dx;
        public final int dy;

        Direction(char symbol, int dx, int dy) {
            this.symbol = symbol;
            this.dx = dx;
            this.dy = dy;
        }

        public static Coords2D getDeltaFromChar(char c) {
            Optional<Direction> direction = Arrays.stream(values())
                    .filter(dir -> dir.symbol == c).findFirst();

            if (direction.isEmpty()) {
                throw new IllegalStateException();
            }

            return new Coords2D(direction.get().dx, direction.get().dy);
        }
    }

    private static String input;

    void main() {
        readFile();

        int part1Result = timeExecution(Day03::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day03::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        Coords2D currPos = new Coords2D(0, 0);
        Set<Coords2D> visited = new HashSet<>();
        visited.add(currPos);

        for (char directionChar : input.toCharArray()) {
            currPos = calculateNewPosition(directionChar, currPos);
            visited.add(currPos);
        }

        return visited.size();
    }

    private static Coords2D calculateNewPosition(char directionChar, Coords2D currPos) {
        Coords2D delta = Direction.getDeltaFromChar(directionChar);
        return new Coords2D(currPos.row + delta.row, currPos.col + delta.col);
    }

    private static int solvePart2() {
        Coords2D santaPos = new Coords2D(0, 0);
        Coords2D roboSantaPos = new Coords2D(0, 0);

        Set<Coords2D> visited = new HashSet<>();
        visited.add(santaPos);

        boolean isSantaMoving = true;

        for (char directionChar : input.toCharArray()) {
            if (isSantaMoving) {
                santaPos = calculateNewPosition(directionChar, santaPos);
                visited.add(santaPos);
                isSantaMoving = false;
            } else {
                roboSantaPos = calculateNewPosition(directionChar, roboSantaPos);
                visited.add(roboSantaPos);
                isSantaMoving = true;
            }
        }

        return visited.size();
    }

    private static void treatInput(String line) {
        input = line;
    }

    private static void readFile() {
        String filename = Day03.class.getCanonicalName().toLowerCase()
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
