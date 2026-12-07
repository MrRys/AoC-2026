import java.io.IOException;
import java.util.*;

public class Day06 extends Day {

    final static private String inputFile = "inputs/day06.txt";

    private final Map<Integer, Node> nodes;
    private final Set<Integer> edges;
    private final Set<Integer> corners;
    private final Set<Integer> center;

    public Day06() {
        nodes = new HashMap<>();
        edges = new HashSet<>();
        center = new HashSet<>();
        corners = new HashSet<>();

        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day06();

        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {

        for (String line : getInput()) {
            int[] nodeArr = Arrays.stream(line.split("[,-]"))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            for (int nodeID : nodeArr) {
                if (!nodes.containsKey(nodeID)) {
                    nodes.put(nodeID, new Node(nodeID));
                }
            }

            for (int i = 1; i < nodeArr.length; i++) {
                nodes.get(nodeArr[0]).addNeighbor(nodeArr[i]);
                nodes.get(nodeArr[i]).addNeighbor(nodeArr[0]);
            }
        }

        for (Node node : nodes.values()) {
            if (node.getNeighborhoodSize() == 2) {
                corners.add(node.getId());
            } else if (node.getNeighborhoodSize() == 3) {
                edges.add(node.getId());
            } else if (node.getNeighborhoodSize() == 4) {
                center.add(node.getId());
            }
        }
    }

    public long part1() {
        int shortestDistance = (int) Math.sqrt(nodes.size()) / 2;

        for (int searchedNodeId : center) {
            PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(Pair::getLength));

            Map<Integer, Integer> visited = new HashMap<>();
            for (Node node : nodes.values()) {
                visited.put(node.getId(), Integer.MAX_VALUE);
            }

            pq.add(new Pair(searchedNodeId, 0));
            visited.put(searchedNodeId, 0);
            int found = 0;

            while (!pq.isEmpty()) {
                Pair pair = pq.poll();
                int currId = pair.getId();
                int currLength = pair.getLength();

                // If the current node is on the edge, and it has the shortest path, it's 1/4 chance the searched Node is in the center
                if (edges.contains(currId) && currLength == shortestDistance) {
                    found++;

                    // If the shortest path to the edge was found 4 times, this is the correct center Node
                    if (found == 4) {
                        return searchedNodeId;
                    }
                }

                Set<Integer> neighborhood = nodes.get(currId).getNeighborhood();
                for (int neighbor : neighborhood) {
                    // If the neighbor Node is on the edge, but the path is too short, searched Node is definitely not the center Node
                    if (edges.contains(neighbor) && currLength + 1 < shortestDistance) {
                        pq.clear();
                        break;
                    }

                    // If path to neighbor Node is too long, and it's not on the edge, this is not the correct path
                    if ((corners.contains(neighbor) || center.contains(neighbor)) && (currLength + 1 > shortestDistance)) {
                        continue;
                    }

                    // Only add already visited neighbors if shorter path was found
                    if (currLength + 1 < visited.get(neighbor)) {
                        pq.add(new Pair(neighbor, currLength + 1));
                        visited.put(neighbor, currLength + 1);
                    }
                }
            }
        }

        return 0;
    }

    public long part2() {
        return 0;
    }

    private static class Node {
        int id;
        Set<Integer> neighbors;

        public Node(int id) {
            this.id = id;
            this.neighbors = new HashSet<>();
        }

        public void addNeighbor(int neighbor) {
            neighbors.add(neighbor);
        }

        public int getNeighborhoodSize() {
            return neighbors.size();
        }

        public int getId() {
            return id;
        }

        public Set<Integer> getNeighborhood() {
            return neighbors;
        }

        @Override
        public String toString() {
            return "[ " + id + ": " + neighbors + " ]";
        }
    }

    private static class Pair {
        int id;
        int length;

        public Pair(int key, int value) {
            this.id = key;
            this.length = value;
        }

        public int getId() {
            return id;
        }

        public int getLength() {
            return length;
        }

        public String toString() {
            return "(" + id + ", " + length + ")";
        }
    }
}