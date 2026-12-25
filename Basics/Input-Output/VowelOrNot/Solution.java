/**
 * Problem: Vowel or Not (GeeksforGeeks - Basic)
 * Given an English alphabet character c, return "YES" if it is a vowel, else "NO".
 */
public class Solution {

    /**
     * Checks whether the given character is an English vowel (case-insensitive).
     *
     * @param c input character
     * @return "YES" if vowel, "NO" otherwise
     */
    public static String isVowel(char c) {
        char lower = Character.toLowerCase(c);
        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            return "YES";
        }
        return "NO";
    }

    private static void runTest(String name, char c, String expected) {
        String actual = isVowel(c);
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    public static void main(String[] args) {
        runTest("Lowercase vowel", 'a', "YES");
        runTest("Uppercase vowel", 'E', "YES");
        runTest("Consonant", 'z', "NO");
        runTest("Uppercase consonant", 'B', "NO");
    }
}
