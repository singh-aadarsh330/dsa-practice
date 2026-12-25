/**
 * Problem: Print With Space (GeeksforGeeks - Basic)
 * Given two strings a and b, return them separated by a single space.
 */
public class Solution {

    /**
     * Joins two strings with a single space between them.
     *
     * @param a first string
     * @param b second string
     * @return a + " " + b
     */
    public static String joinWithSpace(String a, String b) {
        return a + " " + b;
    }

    private static void runTest(String name, String a, String b, String expected) {
        String actual = joinWithSpace(a, b);
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (expected '" + expected + "', got '" + actual + "')");
        }
    }

    public static void main(String[] args) {
        runTest("Sample 1", "Hello", "World", "Hello World");
        runTest("Sample 2", "Geeks", "forGeeks", "Geeks forGeeks");
        runTest("Single chars", "A", "B", "A B");
    }
}
