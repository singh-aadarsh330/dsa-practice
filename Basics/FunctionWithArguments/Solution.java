/**
 * Problem: Function With Arguments (GeeksforGeeks)
 * Topic: Basics / Functions
 *
 * Given two integers a and b, write a function that takes them as arguments
 * and returns their sum.
 */
public class Solution {

    // Returns the sum of two integers a and b.
    public static int argumentFunction(int a, int b) {
        return a + b;
    }

    private static void runTest(String name, int a, int b, int expected) {
        int actual = argumentFunction(a, b);
        if (actual == expected) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " -> expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        runTest("positive numbers", 2, 3, 5);
        runTest("zero values", 0, 0, 0);
        runTest("negative numbers", -4, -6, -10);
        runTest("mixed signs", -5, 12, 7);
        runTest("large numbers", 100000, 200000, 300000);
    }
}
