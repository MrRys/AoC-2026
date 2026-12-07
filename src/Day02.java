import java.io.IOException;

public class Day02 extends Day {

    final static private String inputFile = "inputs/day02.txt";

    private final String waypoints = "roygbv";
    private String program;

    public Day02() {

        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day02();

        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {
        program = getInput().getFirst();
    }

    public long part1() {
        long result = 0;
        char curr = 'r';
        for (char next : program.toCharArray()) {
            result += getDistance(curr, next);
            curr = next;
        }
        return result;
    }

    public long part2() {
        long result = 0;

        long[] counter = countWaypoints();

        int currIdx = 0;
        result += counter[currIdx] * waypoints.length();

        for (int nextIdx = waypoints.length() - 1; nextIdx > 0; nextIdx--) {
            if (counter[nextIdx] == 0) {
                continue;
            }

            result += getDistance(currIdx, nextIdx) + (counter[nextIdx] - 1) * waypoints.length();
            currIdx = nextIdx;
        }

        return result;
    }

    private long getDistance(char curr, char next) {
        int currIdx = waypoints.indexOf(curr);
        int nextIdx = waypoints.indexOf(next);

        return Math.floorMod(nextIdx - currIdx - 1, waypoints.length()) + 1;
    }

    private long getDistance(int currIdx, int nextIdx) {
        return Math.floorMod(nextIdx - currIdx - 1, waypoints.length()) + 1;
    }

    private long[] countWaypoints() {
        long[] counter = new long[waypoints.length()];

        for (char next : program.toCharArray()) {
            switch (next) {
                case 'r' -> counter[0]++;
                case 'o' -> counter[1]++;
                case 'y' -> counter[2]++;
                case 'g' -> counter[3]++;
                case 'b' -> counter[4]++;
                case 'v' -> counter[5]++;
            }
        }
        return counter;
    }
}