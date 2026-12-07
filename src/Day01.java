import java.io.IOException;
import java.util.*;

public class Day01 extends Day {

    final static private String inputFile = "inputs/day01.txt";

    private final List<Pair<Integer, Integer>> ids;

    public Day01() {
        ids = new ArrayList<>();

        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day01();
        
        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {
        Map<Integer, Integer> idCounter = new HashMap<>();

        for (String line : getInput()) {
            Integer id = Integer.parseInt(line);
            if (idCounter.containsKey(id)) {
                idCounter.put(id, idCounter.get(id) + 1);
            } else {
                idCounter.put(id, 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry : idCounter.entrySet()) {
            ids.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
    }

    public long part1() {
        return extractAndMultiply3(Comparator.comparingInt(Pair<Integer, Integer>::getValue).reversed());
    }

    public long part2() {
        return extractAndMultiply3(Comparator.comparingInt(Pair<Integer, Integer>::getValue));
    }

    private long extractAndMultiply3(Comparator<Pair<Integer, Integer>> comparator) {
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>(comparator);
        pq.addAll(ids);

        long result = 1L;
        for (int i = 0; i < 3; i++) {
            Pair<Integer, Integer> poll = pq.poll();
            if (poll != null) {
                result *= poll.getKey();
            }
        }

        return result;
    }

    private static class Pair<K, V> {
        K key;
        V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public String toString() {
            return "(" + key + ", " + value + ")";
        }
    }
}