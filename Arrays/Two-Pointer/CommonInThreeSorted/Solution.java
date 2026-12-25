import java.util.*;

/**
 * Common in 3 Sorted Arrays (GeeksforGeeks - Easy)
 *
 * Given three sorted arrays arr1, arr2, and arr3 (in non-decreasing order),
 * return all distinct elements that appear in all three arrays in sorted order.
 * If no such element exists, return a list containing -1.
 */
public class Solution {

    /**
     * Uses three pointers (i, j, k) to traverse all three sorted arrays simultaneously.
     * Skips duplicate values when a common element is recorded.
     */
    public static List<Integer> commonElements(List<Integer> arr1, List<Integer> arr2, List<Integer> arr3) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0, k = 0;

        while (i < arr1.size() && j < arr2.size() && k < arr3.size()) {
            int a = arr1.get(i);
            int b = arr2.get(j);
            int c = arr3.get(k);

            if (a == b && b == c) {
                result.add(a);
                // Skip duplicates in all three arrays
                while (i < arr1.size() && arr1.get(i) == a) i++;
                while (j < arr2.size() && arr2.get(j) == b) j++;
                while (k < arr3.size() && arr3.get(k) == c) k++;
            } else if (a < b) {
                i++;
            } else if (b < c) {
                j++;
            } else {
                k++;
            }
        }

        if (result.isEmpty()) {
            result.add(-1);
        }
        return result;
    }

    private static void runTest(String name, List<Integer> a, List<Integer> b, List<Integer> c, List<Integer> expected) {
        List<Integer> actual = commonElements(a, b, c);
        if (actual.equals(expected)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        runTest("Standard case",
                Arrays.asList(1, 5, 10, 20, 40, 80),
                Arrays.asList(6, 7, 20, 80, 100),
                Arrays.asList(3, 4, 15, 20, 30, 70, 80, 120),
                Arrays.asList(20, 80));

        runTest("With duplicates",
                Arrays.asList(1, 1, 1, 2, 2, 2),
                Arrays.asList(1, 1, 2, 2, 2),
                Arrays.asList(1, 1, 1, 1, 2, 2, 2, 2),
                Arrays.asList(1, 2));

        runTest("No common elements",
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9),
                Arrays.asList(-1));

        runTest("Single element match",
                Arrays.asList(5),
                Arrays.asList(5),
                Arrays.asList(5),
                Arrays.asList(5));

        runTest("Negative numbers",
                Arrays.asList(-5, -2, 0, 3),
                Arrays.asList(-5, 0, 1, 3),
                Arrays.asList(-5, -1, 0, 4),
                Arrays.asList(-5, 0));
    }
}
