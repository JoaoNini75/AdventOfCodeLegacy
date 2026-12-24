package year2015;

import com.google.gson.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.function.Supplier;

public class Day12 {

    private static String input;

    void main() {
        readFile();

        int part1Result = timeExecution(Day12::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day12::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int sum = 0;

        for (int idx = 0; idx < input.length(); idx++) {
            char currChar = input.charAt(idx);

            if (currChar != '-' && !Character.isDigit(currChar)) {
                continue;
            }

            StringBuilder currNumber = new StringBuilder();

            while (currChar == '-' || Character.isDigit(currChar)) {
                currNumber.append(currChar);
                idx++;
                currChar = input.charAt(idx);
            }

            idx--;

            if (!currNumber.isEmpty()) {
                sum += Integer.parseInt(currNumber.toString());
            }
        }

        return sum;
    }

    private static int solvePart2() {
        JsonElement root = JsonParser.parseString(input);
        return calculateElementSum(root);
    }

    private static int calculateElementSum(JsonElement el) {
        if (el.isJsonObject()) {
            JsonObject obj = el.getAsJsonObject();
            int currSum = 0;

            for (var entry : obj.entrySet()) {
                if (entry.getValue().isJsonPrimitive()) {
                    JsonPrimitive prim = entry.getValue().getAsJsonPrimitive();
                    if (prim.isString() && prim.getAsString().equals("red")) {
                        return 0;
                    }
                }

                currSum += calculateElementSum(entry.getValue());
            }

            return currSum;

        } else if (el.isJsonArray()) {
            JsonArray arr = el.getAsJsonArray();
            int currSum = 0;

            for (JsonElement item : arr) {
                currSum += calculateElementSum(item);
            }

            return currSum;

        } else if (el.isJsonPrimitive()) {
            JsonPrimitive prim = el.getAsJsonPrimitive();

            if (prim.isNumber()) {
                return prim.getAsInt();
            }

            return 0;
        }

        throw new IllegalStateException();
    }

    private static void treatInput(String line) {
        input = line;
    }

    private static void readFile() {
        String filename = Day12.class.getCanonicalName().toLowerCase()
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
