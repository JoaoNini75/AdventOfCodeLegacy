package year2015;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Supplier;

public class Day07 {

    enum Gate {
        DIRECT, AND, OR, NOT, LSHIFT, RSHIFT
    }

    static class Instruction {
        public Gate gate;
        public String arg1Name;
        public String arg2Name;
        public Integer arg1;
        public Integer arg2;
        public Integer signal;

        public Instruction(Gate gate, String arg1Name, String arg2Name,
                           Integer arg1, Integer arg2) {
            this.gate = gate;
            this.arg1Name = arg1Name;
            this.arg2Name = arg2Name;
            this.arg1 = arg1;
            this.arg2 = arg2;
        }
    }

    // key: outWire, value: its instruction
    private static final Map<String, Instruction> instructions = new HashMap<>();

    private static int part1Result;

    void main() {
        readFile();

        part1Result = timeExecution(Day07::solvePart1);
        System.out.println("Part 1 solution: " + part1Result);

        int part2Result = timeExecution(Day07::solvePart2);
        System.out.println("Part 2 solution: " + part2Result);
    }

    private static int solvePart1() {
        return getWireSignal("a");
    }

    private static int solvePart2() {
        for (Instruction entry : instructions.values()) {
            entry.signal = null;
        }

        instructions.get("b").signal = part1Result;

        return getWireSignal("a");
    }

    private static int getWireSignal(String target) {
        //System.out.println("Getting: " + target);
        Instruction instruction = instructions.get(target);

        if (instruction.signal != null) {
            return instruction.signal;
        }

        int signal = switch (instruction.gate) {
            case DIRECT -> getArgValue(instruction.arg1Name, instruction.arg1);

            case AND -> {
                Integer arg1Value = getArgValue(instruction.arg1Name, instruction.arg1);
                Integer arg2Value = getArgValue(instruction.arg2Name, instruction.arg2);
                yield arg1Value & arg2Value;
            }

            case OR -> {
                Integer arg1Value = getArgValue(instruction.arg1Name, instruction.arg1);
                Integer arg2Value = getArgValue(instruction.arg2Name, instruction.arg2);
                yield arg1Value | arg2Value;
            }

            case NOT -> {
                Integer arg1Value = getArgValue(instruction.arg1Name, instruction.arg1);
                yield ~arg1Value;
            }

            case LSHIFT -> {
                Integer arg1Value = getArgValue(instruction.arg1Name, instruction.arg1);
                Integer arg2Value = getArgValue(instruction.arg2Name, instruction.arg2);
                yield arg1Value << arg2Value;
            }

            case RSHIFT -> {
                Integer arg1Value = getArgValue(instruction.arg1Name, instruction.arg1);
                Integer arg2Value = getArgValue(instruction.arg2Name, instruction.arg2);
                yield arg1Value >> arg2Value;
            }
        };

        instruction.signal = signal;
        return signal;
    }

    private static Integer getArgValue(String argName, Integer arg) {
        return arg == null ? getWireSignal(argName) : arg;
    }

    private static void treatInput(String line) {
        String[] mainParts = line.split(" -> ");
        String opAndArgs = mainParts[0];
        String outWire = mainParts[1];

        Gate gate;
        String arg1Name;
        String arg2Name = null;

        if (line.contains("AND")) {
            gate = Gate.AND;
            String[] args = opAndArgs.split(" AND ");
            arg1Name = args[0];
            arg2Name = args[1];
        } else if (line.contains("OR")) {
            gate = Gate.OR;
            String[] args = opAndArgs.split(" OR ");
            arg1Name = args[0];
            arg2Name = args[1];
        } else if (line.contains("NOT")) {
            gate = Gate.NOT;
            arg1Name = opAndArgs.split("NOT ")[1];
        } else if (line.contains("LSHIFT")) {
            gate = Gate.LSHIFT;
            String[] args = opAndArgs.split(" LSHIFT ");
            arg1Name = args[0];
            arg2Name = args[1];
        } else if (line.contains("RSHIFT")) {
            gate = Gate.RSHIFT;
            String[] args = opAndArgs.split(" RSHIFT ");
            arg1Name = args[0];
            arg2Name = args[1];
        } else {
            gate = Gate.DIRECT;
            arg1Name = opAndArgs;
        }

        Integer arg1 = castArgToInteger(arg1Name);
        Integer arg2 = castArgToInteger(arg2Name);

        instructions.put(outWire, new Instruction(gate, arg1Name, arg2Name, arg1, arg2));
    }

    private static Integer castArgToInteger(String arg) {
        try {
            return Integer.parseInt(arg);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void readFile() {
        String filename = Day07.class.getCanonicalName().toLowerCase()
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
