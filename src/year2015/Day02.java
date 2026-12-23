package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Supplier;

public class Day02 {

    record Present(int length, int width, int height) {}

    private static final List<Present> input = new ArrayList<>();

    void main() {
        readFile();

        int part1Result = timeExecution(Day02::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day02::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int paperNeeded = 0;

        for (Present present : input) {
            paperNeeded += calculatePresentPaperNeeded(present);
        }

        return paperNeeded;
    }

    private static int calculatePresentPaperNeeded(Present present) {
        int lwArea = present.length * present.width;
        int whArea = present.width * present.height;
        int hlArea = present.height * present.length;

        return 2 * lwArea + 2 * whArea + 2 * hlArea + Math.min(Math.min(lwArea, whArea), hlArea);
    }

    private static int solvePart2() {
        int ribbonNeeded = 0;

        for (Present present : input) {
            ribbonNeeded += calculatePresentRibbonNeeded(present);
        }

        return ribbonNeeded;
    }

    private static int calculatePresentRibbonNeeded(Present present) {
        int lwPerimeter = 2 * (present.length + present.width);
        int whPerimeter = 2 * (present.width + present.height);
        int hlPerimeter = 2 * (present.height + present.length);
        int presentRibbon = Math.min(Math.min(lwPerimeter, whPerimeter), hlPerimeter);

        int bowRibbon = present.height * present.width * present.length;

        return presentRibbon + bowRibbon;
    }

    private static void treatInput(String line) {
        String[] dimensions = line.split("x");
        input.add(new Present(Integer.parseInt(dimensions[0]),
                Integer.parseInt(dimensions[1]), Integer.parseInt(dimensions[2])));
    }

    private static void readFile() {
        String filename = Day02.class.getCanonicalName().toLowerCase()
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
