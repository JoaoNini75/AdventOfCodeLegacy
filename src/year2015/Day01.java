package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day01 {

    private static String input;

    void main() {
        readFile();

        int part1Result = timeExecution(Day01::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day01::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int floor = 0;

        for (char c : input.toCharArray()) {
            if (c == '(') {
                floor++;
            } else {
                floor--;
            }
        }

        return floor;
    }

    private static int solvePart2() {
        int floor = 0;
        int currCharIdx = 0;

        while (floor != -1) {
            if (input.charAt(currCharIdx++) == '(') {
                floor++;
            } else {
                floor--;
            }
        }

        return currCharIdx;
    }

    private static void treatInput(String line) {
        input = line;
    }

    private static void readFile() {
        String filename = Day01.class.getCanonicalName().toLowerCase()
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
