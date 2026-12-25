/**
 * Power of 2 (GeeksforGeeks - Basic/Easy)
 *
 * Given a non-negative integer n, determine whether it is a power of 2.
 */
public class Solution {

    /**
     * A positive integer is a power of 2 iff it has exactly one set bit in binary,
     * which holds precisely when (n & (n - 1)) == 0.
     */
    public static boolean isPowerofTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    private static void runTest(String name, int n, boolean expected) {
        boolean actual = isPowerofTwo(n);
        if (actual == expected) {
            System.out.println("PASS: " + name + " (n=" + n + ") -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (n=" + n + ") | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        runTest("Zero", 0, false);
        runTest("One (2^0)", 1, true);
        runTest("Two (2^1)", 2, true);
        runTest("Not a power of 2", 3, false);
        runTest("Large power of 2 (2^20)", 1 << 20, true);
        runTest("Negative number", -8, false);
        runTest("Near power of 2", 98, false);
    }
}
