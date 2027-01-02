/**
 * Print GFG n times (GeeksforGeeks - Basic Recursion)
 *
 * Print "GFG" N times separated by spaces using recursion.
 *
 * Time Complexity: O(N) - makes N recursive calls.
 * Space Complexity: O(N) - recursion call stack depth is N.
 */
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Solution {

    /**
     * Recursively prints "GFG" followed by a space N times.
     */
    public static void printGfg(int N) {
        if (N <= 0) {
            return;
        }
        System.out.print("GFG ");
        printGfg(N - 1);
    }

    private static String captureOutput(int n) {
        PrintStream original = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(baos));
            printGfg(n);
        } finally {
            System.setOut(original);
        }
        return baos.toString();
    }

    private static void check(String name, int n, String expected) {
        String actual = captureOutput(n);
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " | expected=\"" + expected + "\" actual=\"" + actual + "\"");
        }
    }

    public static void main(String[] args) {
        check("n=5", 5, "GFG GFG GFG GFG GFG ");
        check("n=1", 1, "GFG ");
        check("n=0", 0, "");
        check("n=-3", -3, "");
        check("n=3", 3, "GFG GFG GFG ");
    }
}
