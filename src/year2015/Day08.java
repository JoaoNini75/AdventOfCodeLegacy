package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Supplier;

public class Day08 {

    private static final List<String> input = new ArrayList<>();

    void main() {
        readFile();

        int part1Result = timeExecution(Day08::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day08::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int totalDifference = 0;

        for (String string : input) {
            totalDifference += calculateLengthDifference1(string);
        }

        return totalDifference;
    }

    private static int calculateLengthDifference1(String string) {
        int inMemoryLength = 0;

        for (int i = 1; i < string.length() - 1; i++) {
            inMemoryLength++;

            if (string.charAt(i) == '\\') {
                char nextChar = string.charAt(i+1);

                if (nextChar == '\\' || nextChar == '\"') {
                    i++;
                } else if (nextChar == 'x') {
                    i += 3;
                }
            }
        }

        return string.length() - inMemoryLength;
    }

    private static int solvePart2() {
        int totalDifference = 0;

        for (String string : input) {
            totalDifference += calculateLengthDifference2(string);
        }

        return totalDifference;
    }

    private static int calculateLengthDifference2(String string) {
        int difference = 2;

        for (char c : string.toCharArray()) {
            if (c == '"' || c == '\\') {
                difference++;
            }
        }

        return difference;
    }

    private static void treatInput(String line) {
        input.add(line);
    }

    private static void readFile() {
        String filename = Day08.class.getCanonicalName().toLowerCase()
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
