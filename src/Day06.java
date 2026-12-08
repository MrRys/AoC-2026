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

            for (int nodeId : nodeArr) {
                if (!nodes.containsKey(nodeId)) {
                    nodes.put(nodeId, new Node(nodeId));
                }
            }

            for (int i = 1; i < nodeArr.length; i++) {
                nodes.get(nodeArr[0]).addNeighbor(nodeArr[i]);
                nodes.get(nodeArr[i]).addNeighbor(nodeArr[0]);
            }
        }

        for (Node node : nodes.values()) {
            if (node.getNeighborhoodSize() == 4) {
                center.add(node.getNodeId());
            } else if (node.getNeighborhoodSize() == 3) {
                edges.add(node.getNodeId());
            } else if (node.getNeighborhoodSize() == 2) {
                corners.add(node.getNodeId());
            }
        }
    }

    public long part1() {
        return findCenterNode();
    }

    public long part2() {
        return 0;
    }

    public long findCenterNode() {
        int correctPathLength = (int) Math.sqrt(nodes.size()) / 2;

        for (int searchedNodeId : center) {
            PriorityQueue<PathNode> pq = new PriorityQueue<>(Comparator.comparingInt(PathNode::getLength));

            Map<Integer, Integer> visitedNodes = new HashMap<>();
            for (Node node : nodes.values()) {
                visitedNodes.put(node.getNodeId(), Integer.MAX_VALUE);
            }

            pq.add(new PathNode(searchedNodeId, 0));
            visitedNodes.put(searchedNodeId, 0);
            int foundEdges = 0;

            while (!pq.isEmpty()) {
                PathNode currPathNode = pq.poll();
                int currNodeId = currPathNode.getNodeId();
                int currLength = currPathNode.getLength();

                // If the current node is on the edge, and the path to it was the correct length, it's 1/4 chance the searched Node is in the center
                if (edges.contains(currNodeId) && currLength == correctPathLength) {
                    foundEdges++;

                    // If the shortest path to the edge was found 4 times, this is the correct center Node
                    if (foundEdges == 4) {
                        return searchedNodeId;
                    }
                }

                Set<Integer> neighborhood = nodes.get(currNodeId).getNeighborhood();
                for (int neighbor : neighborhood) {
                    // If the neighbor Node is on the edge, but the path is too short, searched Node is definitely not the center Node
                    if (edges.contains(neighbor) && currLength + 1 < correctPathLength) {
                        pq.clear();
                        break;
                    }

                    // If path to neighbor Node is too long, and it's not on the edge, this is not the correct path
                    if ((corners.contains(neighbor) || center.contains(neighbor)) && (currLength + 1 > correctPathLength)) {
                        continue;
                    }

                    // Only add already visited neighbors if shorter path was found
                    if (currLength + 1 < visitedNodes.get(neighbor)) {
                        pq.add(new PathNode(neighbor, currLength + 1));
                        visitedNodes.put(neighbor, currLength + 1);
                    }
                }
            }
        }

        return 0;
    }

    private static class Node {
        int nodeId;
        Set<Integer> neighbors;

        public Node(int nodeId) {
            this.nodeId = nodeId;
            this.neighbors = new HashSet<>();
        }

        public int getNodeId() {
            return nodeId;
        }

        public void addNeighbor(int neighbor) {
            neighbors.add(neighbor);
        }

        public Set<Integer> getNeighborhood() {
            return neighbors;
        }

        public int getNeighborhoodSize() {
            return neighbors.size();
        }

        @Override
        public String toString() {
            return "[ " + nodeId + ": " + neighbors + " ]";
        }
    }

    private static class PathNode {
        int id;
        int length;

        public PathNode(int key, int value) {
            this.id = key;
            this.length = value;
        }

        public int getNodeId() {
            return id;
        }

        public int getLength() {
            return length;
        }

        public String toString() {
            return "(" + id + ", " + length + ")";
        }
    }

    private static class NodeCoord {
        int x;
        int y;

        public NodeCoord(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

}