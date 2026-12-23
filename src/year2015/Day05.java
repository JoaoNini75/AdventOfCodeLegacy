package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day05 {

    private static final String[] DISALLOWED_STRINGS = new String[] {"ab", "cd", "pq", "xy"};

    private static final List<String> input = new ArrayList<>();

    void main() {
        readFile();

        int part1Result = timeExecution(Day05::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day05::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int niceStrings = 0;

        for (String string : input) {
            if (isStringNice1(string)) {
                niceStrings++;
            }
        }

        return niceStrings;
    }

    private static boolean isStringNice1(String string) {
        int vowelCount = 0;
        boolean repeatedLetter = false;

        for (int currIdx = 0; currIdx < string.length() - 1; currIdx++) {
            char currChar = string.charAt(currIdx);
            char nextChar = string.charAt(currIdx + 1);
            String currString = currChar + "" + nextChar;

            if (isStringDisallowed(currString)) {
                return false;
            }

            if (isVowel(currChar)) {
                vowelCount++;
            }

            if (currChar == nextChar) {
                repeatedLetter = true;
            }
        }

        if (isVowel(string.charAt(string.length() - 1))) {
            vowelCount++;
        }

        return repeatedLetter && vowelCount >= 3;
    }

    private static boolean isStringDisallowed(String string) {
        for (String disallowedString : DISALLOWED_STRINGS) {
            if (disallowedString.equals(string)) {
                return true;
            }
        }

        return false;
    }

    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' ||c == 'o' || c == 'u';
    }

    private static int solvePart2() {
        int niceStrings = 0;

        for (String string : input) {
            boolean isStringNice = isStringNice2(string);
            System.out.println("String: " + string + " is nice: " + isStringNice);
            if (isStringNice) {
                niceStrings++;
            }
        }

        return niceStrings;
    }

    private static boolean isStringNice2(String string) {
        Set<String> substrings = new HashSet<>();
        boolean hasRepeatingSubstring = false;

        int lastSubstringStartIndex = -1;
        String lastSubstring = "";
        String currSubString;

        for (int currIdx = 0; currIdx < string.length() - 1; currIdx++) {
            currSubString = string.substring(currIdx, currIdx + 2);

            if (currSubString.equals(lastSubstring) && lastSubstringStartIndex == currIdx - 1) {
                continue;
            } else if (substrings.contains(currSubString)) {
                hasRepeatingSubstring = true;
                break;
            } else {
                substrings.add(currSubString);
            }

            lastSubstring = currSubString;
            lastSubstringStartIndex = currIdx;
        }

        if (!hasRepeatingSubstring) {
            return false;
        }

        for (int currIdx = 0; currIdx < string.length() - 2; currIdx++) {
            char letter1 = string.charAt(currIdx);
            char letter3 = string.charAt(currIdx + 2);

            if (letter1 == letter3) {
                return true;
            }
        }

        return false;
    }

    private static void treatInput(String line) {
        input.add(line);
    }

    private static void readFile() {
        String filename = Day05.class.getCanonicalName().toLowerCase()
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
