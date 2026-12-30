/**
 * Container With Most Water (Medium)
 *
 * Given an integer array height of length n, find two lines that together
 * with the x-axis form a container such that the container contains the most
 * water. Return the maximum amount of water a container can store.
 */
public class Solution {

    /**
     * Computes the maximum water area using the two-pointer technique.
     *
     * @param height non-negative heights of vertical lines
     * @return maximum water area that can be contained
     */
    public static int maxArea(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;
        int best = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            best = Math.max(best, width * minHeight);

            // Advance the shorter side since moving the taller side can only
            // reduce width without increasing the limiting height.
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return best;
    }

    private static void check(String name, int actual, int expected) {
        if (actual == expected) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " -> expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check("Example 1", maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49);
        check("Two elements", maxArea(new int[]{1, 1}), 1);
        check("Zeros present", maxArea(new int[]{0, 5, 0, 5, 0}), 10);
        check("Strictly increasing", maxArea(new int[]{1, 2, 3, 4, 5}), 6);
        check("Single element", maxArea(new int[]{5}), 0);
    }
}
