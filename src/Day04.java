import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day04 extends Day {

    final static private String inputFile = "inputs/day04.txt";
    private List<String> barcodes;

    public Day04() {
        try {
            readFile(inputFile);
            parseInput();
        } catch (IOException e) {
            System.out.println("Error: Input file not found.");
        }
    }

    static void main() {
        Day solution = new Day04();

        double time = System.currentTimeMillis();
        System.out.println("Part 1: " + solution.part1());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");

        time = System.currentTimeMillis();
        System.out.println("Part 2: " + solution.part2());
        System.out.println("Time: " + (System.currentTimeMillis() - time) / 1000 + "s");
    }

    void parseInput() {
        barcodes = getInput();
    }

    public long part1() {
        long result = 0;

        for (String barcode : barcodes) {
            result += getMinInstructions(barcode);
        }

        return result;
    }

    public long part2() {
        StringBuilder theBarcode = new StringBuilder();

        for (String barcode : barcodes) {
            theBarcode.append(barcode);
        }

        return getMinInstructions(theBarcode.toString());
    }

    private long getMinInstructions(String barcode) {
        for (int length = 1; length < barcode.length(); length++) {
            if (isCorrectLength(barcode, length)) {
                return length;
            }
        }
        return barcode.length();
    }

    private boolean isCorrectLength(String barcode, int length) {
        List<String> subBarcodes = getSubBarcodes(barcode, length);

        for (int i = 0; i < subBarcodes.size() - 1; i++) {
            for (int j = i + 1; j < subBarcodes.size(); j++) {
                if (!isEqualBarcode(subBarcodes.get(i), subBarcodes.get(j))) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean isEqualBarcode(String barcode1, String barcode2) {
        for (int i = 0; i < Math.min(barcode1.length(), barcode2.length()); i++) {
            if (barcode1.charAt(i) == '?' || barcode2.charAt(i) == '?') {
                continue;
            }
            if (barcode1.charAt(i) != barcode2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private List<String> getSubBarcodes(String barcode, int length) {
        List<String> subBarcodes = new ArrayList<>();

        for (int start = 0, end = length; start < barcode.length(); start += length, end += length) {
            subBarcodes.add(barcode.substring(start, Math.min(end, barcode.length())));
        }

        return subBarcodes;
    }
}