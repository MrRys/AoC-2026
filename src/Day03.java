import java.io.IOException;
import java.util.List;

public class Day03 extends Day {

    final static private String inputFile = "inputs/day03.txt";

    private List<String> forest = null;

    public Day03() {

        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day03();
        
        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {
        forest = getInput();
    }

    public long part1() {
        long result = 0;
        int height = forest.size();
        int width = forest.getFirst().length();

        for (int h = 0; h < height - 1; h++) {
            for (int w = 0; w < width - 1; w++) {
                if (forest.get(h).charAt(w) != '#') {
                    continue;
                }

                int maxSize = Math.min(height - h, width - w);
                for (int s = 1; s < maxSize; s++) {
                    if (forest.get(h).charAt(w + s) == '#' &&
                            forest.get(h + s).charAt(w) == '#' &&
                            forest.get(h + s).charAt(w + s) == '#') {
                        result++;
                    }
                }
            }
        }

        return result;
    }

    public long part2() {
        long result = 0;
        int height = forest.size();
        int width = forest.getFirst().length();

        for (int h = 0; h < height - 1; h++) {
            for (int w = 0; w < width - 1; w++) {
                if (forest.get(h).charAt(w) != '#') {
                    continue;
                }

                int maxSize = Math.min(height, width - w + height - h);
                for (int dW = 1; dW <= maxSize; dW++) {
                    for (int dH = 0; dH < maxSize; dH++) {
                        if (h + dH >= height || h + dW >= height || h + dW + dH >= height ||
                                w + dW >= width || w - dH < 0 || w - dH + dW < 0) {
                            continue;
                        }

                        if (forest.get(h + dH).charAt(w + dW) == '#' &&
                                forest.get(h + dW).charAt(w - dH) == '#' &&
                                forest.get(h + dW + dH).charAt(w - dH + dW) == '#'
                        ) {
                            result++;
                        }
                    }
                }
            }
        }

        return result;
    }
}