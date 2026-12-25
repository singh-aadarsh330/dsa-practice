/**
 * Problem: Evaluate Formulae (GeeksforGeeks - Basic)
 * Given four integers a, b, c, and d, evaluate the formula: ((a + b) / c) + d.
 * Note: Integer division is used as specified by the problem.
 */
public class Solution {

    /**
     * Evaluates ((a + b) / c) + d using integer arithmetic.
     *
     * @param a first integer
     * @param b second integer
     * @param c divisor (must be non-zero)
     * @param d integer added after division
     * @return result of ((a + b) / c) + d
     */
    public static int calculate(int a, int b, int c, int d) {
        return ((a + b) / c) + d;
    }

    private static void runTest(String name, int a, int b, int c, int d, int expected) {
        int actual = calculate(a, b, c, d);
        if (actual == expected) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    public static void main(String[] args) {
        runTest("Sample 1", 10, 4, 7, 9, 11);
        runTest("Sample 2", 5, 6, 8, 9, 10);
        runTest("Negative values", -10, 4, 3, 5, 3);
        runTest("Zero numerator", -5, 5, 4, 7, 7);
    }
}
