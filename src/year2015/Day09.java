package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.function.Supplier;

public class Day09 {

    record Path(String otherLocation, int distance) {}

    record Connection(String loc1, String loc2) {}

    private static final Map<String, List<Path>> locationDistances = new HashMap<>();
    private static final Map<Connection, Integer> distances = new HashMap<>();

    void main() {
        readFile();

        int part1Result = timeExecution(Day09::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day09::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        int shortestPath = Integer.MAX_VALUE;

        for (Map.Entry<String, List<Path>> entry : locationDistances.entrySet()) {
            Set<String> visited = new HashSet<>();
            visited.add(entry.getKey());
            int sourceShortestPath = calculateShortestPath(entry.getKey(), entry.getValue(), visited);
            shortestPath = Math.min(shortestPath, sourceShortestPath);
        }

        return shortestPath;
    }

    private static int calculateShortestPath(String source, final List<Path> locations, Set<String> visited) {
        if (visited.size() == locationDistances.size()) {
            return 0;
        }

        int shortestPath = Integer.MAX_VALUE;

        for (int i = 0; i < locations.size(); i++) {
            String nextLocation = locations.get(i).otherLocation;

            if (visited.contains(nextLocation)) {
                continue;
            }

            Set<String> nextVisited = new HashSet<>(visited.stream().toList());
            nextVisited.add(nextLocation);

            int sourceToNextLocationDistance = distances.get(new Connection(source, nextLocation));
            int currSourcePath = calculateShortestPath(nextLocation, locations, nextVisited)
                    + sourceToNextLocationDistance;
            shortestPath = Math.min(shortestPath, currSourcePath);
        }

        return shortestPath;
    }

    private static int solvePart2() {
        int longestPath = Integer.MIN_VALUE;

        for (Map.Entry<String, List<Path>> entry : locationDistances.entrySet()) {
            Set<String> visited = new HashSet<>();
            visited.add(entry.getKey());
            int sourceLongestPath = calculateLongestPath(entry.getKey(), entry.getValue(), visited);
            longestPath = Math.max(longestPath, sourceLongestPath);
        }

        return longestPath;
    }

    private static int calculateLongestPath(String source, final List<Path> locations, Set<String> visited) {
        if (visited.size() == locationDistances.size()) {
            return 0;
        }

        int longestPath = Integer.MIN_VALUE;

        for (int i = 0; i < locations.size(); i++) {
            String nextLocation = locations.get(i).otherLocation;

            if (visited.contains(nextLocation)) {
                continue;
            }

            Set<String> nextVisited = new HashSet<>(visited.stream().toList());
            nextVisited.add(nextLocation);

            int sourceToNextLocationDistance = distances.get(new Connection(source, nextLocation));
            int currSourcePath = calculateLongestPath(nextLocation, locations, nextVisited)
                    + sourceToNextLocationDistance;
            longestPath = Math.max(longestPath, currSourcePath);
        }

        return longestPath;
    }

    private static void treatInput(String line) {
        String location1 = line.split(" to ")[0];
        String location2 = line.split(" to ")[1].split(" = ")[0];
        int distance = Integer.parseInt(line.split(" to ")[1].split(" = ")[1]);

        distances.put(new Connection(location1, location2), distance);
        distances.put(new Connection(location2, location1), distance);

        List<Path> location1List = locationDistances.getOrDefault(location1, new ArrayList<>());
        List<Path> location2List = locationDistances.getOrDefault(location2, new ArrayList<>());

        location1List.add(new Path(location2, distance));
        location2List.add(new Path(location1, distance));

        locationDistances.put(location1, location1List);
        locationDistances.put(location2, location2List);
    }

    private static void readFile() {
        String filename = Day09.class.getCanonicalName().toLowerCase()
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
