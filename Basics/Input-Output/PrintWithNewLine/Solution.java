/**
 * Problem: Print with New Line (GeeksforGeeks - Basic)
 * Given a string (e.g., "Geeks for Geeks"), print each word on a separate line.
 */
public class Solution {

    /**
     * Splits the input text into whitespace-delimited words and joins them
     * with newline characters so each word appears on its own line.
     *
     * @param text input string containing words separated by whitespace
     * @return string with each word on a new line, or empty string if blank/null
     */
    public static String formatWithNewLine(String text) {
        if (text == null) {
            return "";
        }
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return "";
        }
        // Split on one or more whitespace characters and join with '\n'
        String[] words = trimmed.split("\\s+");
        return String.join("\n", words);
    }

    /**
     * Prints each word of the given string on a new line to standard output.
     *
     * @param text input string
     */
    public static void printNewLine(String text) {
        String formatted = formatWithNewLine(text);
        if (!formatted.isEmpty()) {
            System.out.println(formatted);
        }
    }

    private static void runTest(String name, String input, String expected) {
        String actual = formatWithNewLine(input);
        if (expected.equals(actual)) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " (expected '" + expected.replace("\n", "\\n")
                    + "', got '" + actual.replace("\n", "\\n") + "')");
        }
    }

    public static void main(String[] args) {
        runTest("Sample Geeks for Geeks", "Geeks for Geeks", "Geeks\nfor\nGeeks");
        runTest("Two words", "Hello World", "Hello\nWorld");
        runTest("Single word", "Java", "Java");
        runTest("Extra spaces", "  One   Two  Three  ", "One\nTwo\nThree");
        runTest("Empty string", "", "");
        runTest("Null input", null, "");
    }
}
