package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day10 {

    private static String input;

    void main() {
        readFile();

        int part1Result = timeExecution(Day10::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day10::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        return solve(40);
    }

    private static int solvePart2() {
        return solve(50);
    }

    private static int solve(int iterations) {
        StringBuilder currSequence = new StringBuilder(input);
        StringBuilder nextSequence;

        for (int iteration = 0; iteration < iterations; iteration++) {
            nextSequence = new StringBuilder();

            for (int idx = 0; idx < currSequence.length(); idx++) {
                char currChar = currSequence.charAt(idx);
                int charCount = 0;

                while (idx < currSequence.length() && currChar == currSequence.charAt(idx)) {
                    charCount++;
                    idx++;
                }

                idx--;
                nextSequence.append(charCount).append(currChar);
            }

            currSequence = nextSequence;
        }

        return currSequence.length();
    }

    private static void treatInput(String line) {
        input = line;
    }

    private static void readFile() {
        String filename = Day10.class.getCanonicalName().toLowerCase()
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
