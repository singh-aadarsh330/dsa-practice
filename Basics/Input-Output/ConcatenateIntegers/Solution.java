/**
 * Problem: Concatenate Integers (GeeksforGeeks - Basic)
 * Given two integers a and b, concatenate their digits and return the result as a String.
 */
public class Solution {

    /**
     * Concatenates two integers by converting them to strings.
     *
     * @param a first integer
     * @param b second integer
     * @return concatenated string representation of a followed by b
     */
    public static String concatenate(int a, int b) {
        return String.valueOf(a) + b;
    }

    private static void runTest(String name, int a, int b, String expected) {
        String actual = concatenate(a, b);
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    public static void main(String[] args) {
        runTest("Sample 1", 5, 6, "56");
        runTest("Sample 2", 1, 2, "12");
        runTest("Multi-digit", 123, 456, "123456");
        runTest("With zero", 0, 7, "07");
    }
}
