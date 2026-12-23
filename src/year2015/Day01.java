package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day01 {

    void main() {
        readFile();

        long part1Result = timeExecution(Day01::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        long part2Result = timeExecution(Day01::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static long solvePart1() {
        return 0;
    }

    private static long solvePart2() {
        return 0;
    }

    private static void treatInput(String line) {

    }

    private static void readFile() {
        String filename = Day01.class.getCanonicalName().toLowerCase() + ".txt";
        File myObj = new File(System.getProperty("user.dir") + "/input/" + filename);

        try (Scanner myReader = new Scanner(myObj)) {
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
