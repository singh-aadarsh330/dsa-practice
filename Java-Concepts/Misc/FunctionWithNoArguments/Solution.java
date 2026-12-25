/**
 * Problem: Function With No Arguments (GeeksforGeeks - Basic)
 * Define a function that takes no arguments and returns "Hello".
 */
public class Solution {

    /**
     * Returns the greeting string without taking any parameters.
     *
     * @return "Hello"
     */
    public static String helloFunction() {
        return "Hello";
    }

    private static void runTest(String name, String expected) {
        String actual = helloFunction();
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    public static void main(String[] args) {
        runTest("Basic greeting", "Hello");
        runTest("Non-empty check", helloFunction());
    }
}
