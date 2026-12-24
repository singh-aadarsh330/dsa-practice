/**
 * Allocate Minimum Pages (GeeksforGeeks - Medium)
 *
 * Given an array of page counts of books and k students, assign contiguous
 * books to each student so that every student gets at least one book and the
 * maximum number of pages assigned to any student is minimized.
 */
public class Solution {

    // Returns the minimum possible value of the maximum pages assigned to a student.
    public static int findPages(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) {
            return -1;
        }

        int low = 0;
        int high = 0;
        for (int pages : arr) {
            if (pages > low) low = pages;
            high += pages;
        }

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canAllocate(arr, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    // Checks if all books can be allocated to at most k students with max limit.
    private static boolean canAllocate(int[] arr, int k, int maxPages) {
        int students = 1;
        int currentSum = 0;

        for (int pages : arr) {
            if (currentSum + pages > maxPages) {
                students++;
                currentSum = pages;
                if (students > k) return false;
            } else {
                currentSum += pages;
            }
        }
        return true;
    }

    private static void check(String name, int actual, int expected) {
        if (actual == expected) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " -> expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check("Example 1", findPages(new int[]{12, 34, 67, 90}, 2), 113);
        check("Example 2", findPages(new int[]{15, 17, 20}, 5), -1);
        check("Single student", findPages(new int[]{22, 23, 67}, 1), 112);
        check("One book each", findPages(new int[]{10, 20, 30}, 3), 30);
    }
}
