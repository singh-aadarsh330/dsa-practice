import java.util.Arrays;

/**
 * Rotate by 90 degree (GeeksforGeeks - Medium)
 *
 * Given a square matrix mat[][], rotate it by 90 degrees in the
 * anti-clockwise direction in-place without using extra space.
 */
public class Solution {

    // Rotates the square matrix 90 degrees anti-clockwise in-place.
    public static void rotateBy90(int[][] mat) {
        int n = mat.length;

        // Step 1: Transpose the matrix.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }

        // Step 2: Reverse each column.
        for (int j = 0; j < n; j++) {
            int top = 0;
            int bottom = n - 1;
            while (top < bottom) {
                int temp = mat[top][j];
                mat[top][j] = mat[bottom][j];
                mat[bottom][j] = temp;
                top++;
                bottom--;
            }
        }
    }

    private static boolean matricesEqual(int[][] a, int[][] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!Arrays.equals(a[i], b[i])) return false;
        }
        return true;
    }

    private static void check(String name, int[][] mat, int[][] expected) {
        rotateBy90(mat);
        if (matricesEqual(mat, expected)) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " -> got " + Arrays.deepToString(mat));
        }
    }

    public static void main(String[] args) {
        check("3x3 matrix",
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][]{{3, 6, 9}, {2, 5, 8}, {1, 4, 7}});

        check("2x2 matrix",
                new int[][]{{1, 2}, {3, 4}},
                new int[][]{{2, 4}, {1, 3}});

        check("1x1 matrix",
                new int[][]{{42}},
                new int[][]{{42}});
    }
}
