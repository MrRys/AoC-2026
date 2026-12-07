import java.io.IOException;
import java.util.*;

public class Day05 extends Day {

    final static private String inputFile = "inputs/day05.txt";
    private List<int[]> instructions;

    public Day05() {
        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day05();

        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {
        instructions = parseInstructions(List.of(getInput().getFirst().split(" ")));
    }

    public long part1() {
        Set<Integer> unique = getUniqueNumbers3Press();

        long result = 0;
        for (Integer number : unique) {
            result += number;
        }

        return result;
    }

    public long part2() {
        Set<Integer> unique = getUniqueNumbersUnder10000();

        long result = 0;
        for (Integer number : unique) {
            result += number;
        }

        return result;
    }

    private Set<Integer> getUniqueNumbers3Press() {
        Set<Integer> unique = new HashSet<>();

        boolean firstQueue = true;
        Queue<Integer> queue;
        Queue<Integer> queue1 = new LinkedList<>();
        Queue<Integer> queue2 = new LinkedList<>();

        queue1.add(0);
        unique.add(0);

        for (int press = 0; press < 3; press++) {

            if (firstQueue) {
                queue = queue1;
            } else {
                queue = queue2;
            }

            while (!queue.isEmpty()) {
                int currNumber = queue.poll();

                for (int[] instruction : instructions) {
                    int newNumber = doInstruction(instruction, currNumber);

                    if (unique.contains(newNumber)) {
                        continue;
                    }
                    unique.add(newNumber);

                    if (firstQueue) {
                        queue2.add(newNumber);
                    } else {
                        queue1.add(newNumber);
                    }
                }
            }

            firstQueue = !firstQueue;
        }

        return unique;
    }

    private Set<Integer> getUniqueNumbersUnder10000() {
        Set<Integer> unique = new HashSet<>();

        boolean firstQueue = true;
        Queue<Integer> queue;
        Queue<Integer> queue1 = new LinkedList<>();
        Queue<Integer> queue2 = new LinkedList<>();

        queue1.add(0);
        unique.add(0);

        while (!queue1.isEmpty() || !queue2.isEmpty()) {

            if (firstQueue) {
                queue = queue1;
            } else {
                queue = queue2;
            }

            while (!queue.isEmpty()) {
                int currNumber = queue.poll();

                for (int[] instruction : instructions) {
                    int newNumber = doInstruction(instruction, currNumber);

                    if (newNumber / 10000 > 0 || unique.contains(newNumber)) {
                        continue;
                    }
                    unique.add(newNumber);

                    if (firstQueue) {
                        queue2.add(newNumber);
                    } else {
                        queue1.add(newNumber);
                    }
                }
            }

            firstQueue = !firstQueue;
        }

        return unique;
    }

    private int doInstruction(int[] instruction, int currNumber) {
        int newNumber = 0;

        switch (instruction[0]) {
            case 0 -> newNumber = doAppend(currNumber, instruction[1]);
            case 1 -> newNumber = doMultiply(currNumber, instruction[1]);
            case 2 -> newNumber = doDivide(currNumber, instruction[1]);
            case 3 -> newNumber = doReplace(currNumber, instruction[1], instruction[2]);
            case 4 -> newNumber = doOct(currNumber);
            case 5 -> newNumber = doBKSP(currNumber);
        }

        return newNumber;
    }

    private int doAppend(int currNumber, int appendNumber) {
        return Integer.parseInt(String.valueOf(currNumber).concat(String.valueOf(appendNumber)));
    }

    private int doMultiply(int currNumber, int multiplyNumber) {
        return currNumber * multiplyNumber;
    }

    private int doDivide(int currNumber, int divideNumber) {
        return currNumber / divideNumber;
    }

    private int doReplace(int currNumber, int fromNumber, int toNumber) {
        String currStrNumber = String.valueOf(currNumber);
        String fromStrNumber = String.valueOf(fromNumber);
        String toStrNumber = String.valueOf(toNumber);

        return Integer.parseInt(currStrNumber.replace(fromStrNumber, toStrNumber));
    }

    private int doOct(int currNumber) {
        return Integer.parseInt(Integer.toOctalString(currNumber));
    }

    private int doBKSP(int currNumber) {
        String currStrNumber = String.valueOf(currNumber);
        String subStrNumber = currStrNumber.substring(0, currStrNumber.length() - 1);
        if (subStrNumber.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(subStrNumber);
    }

    private List<int[]> parseInstructions(List<String> strInstructions) {
        List<int[]> instructions = new ArrayList<>();

        for (String strInstruction : strInstructions) {
            strInstruction = strInstruction.substring(1, strInstruction.length() - 1);

            if (strInstruction.equals("bksp")) {
                instructions.add(new int[]{5});
            } else if (strInstruction.equals("oct")) {
                instructions.add(new int[]{4});
            } else if (strInstruction.contains("->")) {
                int first = Integer.parseInt(strInstruction.substring(0, strInstruction.indexOf('-')));
                int second = Integer.parseInt(strInstruction.substring(strInstruction.indexOf('>') + 1));
                instructions.add(new int[]{3, first, second});
            } else if (strInstruction.startsWith("/")) {
                int first = Integer.parseInt(strInstruction.substring(1, strInstruction.length()));
                instructions.add(new int[]{2, first});
            } else if (strInstruction.startsWith("*")) {
                int first = Integer.parseInt(strInstruction.substring(1, strInstruction.length()));
                instructions.add(new int[]{1, first});
            } else {
                int first = Integer.parseInt(strInstruction);
                instructions.add(new int[]{0, first});
            }

        }

        return instructions;
    }
}