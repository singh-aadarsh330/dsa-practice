/**
 * Nth Fibonacci Number (GeeksforGeeks - Easy)
 *
 * Given a non-negative integer n, return the nth Fibonacci number.
 * F(0) = 0, F(1) = 1, F(n) = F(n - 1) + F(n - 2) for n >= 2.
 */
public class Solution {

    /**
     * Iterative bottom-up calculation using O(1) auxiliary space.
     * Computes F(n) modulo 10^9 + 7 to stay within 32-bit int range for large n.
     */
    public static int nthFibonacci(int n) {
        final int MOD = 1_000_000_007;
        if (n <= 1) {
            return n;
        }
        int prev2 = 0; // F(0)
        int prev1 = 1; // F(1)
        for (int i = 2; i <= n; i++) {
            int curr = (prev1 + prev2) % MOD;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    private static void runTest(String name, int n, int expected) {
        int actual = nthFibonacci(n);
        if (actual == expected) {
            System.out.println("PASS: " + name + " (n=" + n + ") -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (n=" + n + ") | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        runTest("Base case F(0)", 0, 0);
        runTest("Base case F(1)", 1, 1);
        runTest("Small F(2)", 2, 1);
        runTest("Standard F(5)", 5, 5);
        runTest("Standard F(10)", 10, 55);
        runTest("Larger F(20)", 20, 6765);
    }
}
