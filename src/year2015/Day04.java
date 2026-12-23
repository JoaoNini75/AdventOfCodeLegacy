package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.function.Supplier;

public class Day04 {

    private static String secretKey;

    void main() {
        readFile();

        int part1Result = timeExecution(Day04::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day04::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int answer = 1;
        MessageDigest md = null;
        String hash = "     ";

        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.getStackTrace();
            System.exit(1);
        }

        while (!hash.startsWith("00000")) {
            md.update((secretKey + answer++).getBytes());
            byte[] digest = md.digest();
            hash = HexFormat.of().formatHex(digest);
        }

        return answer - 1;
    }

    private static int solvePart2() {
        int answer = 1;
        MessageDigest md = null;
        String hash = "     ";

        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.getStackTrace();
            System.exit(1);
        }

        while (!hash.startsWith("000000")) {
            md.update((secretKey + answer++).getBytes());
            byte[] digest = md.digest();
            hash = HexFormat.of().formatHex(digest);
        }

        return answer - 1;
    }

    private static void treatInput(String line) {
        secretKey = line;
    }

    private static void readFile() {
        String filename = Day04.class.getCanonicalName().toLowerCase()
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
