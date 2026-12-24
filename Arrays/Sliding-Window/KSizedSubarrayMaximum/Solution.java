import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * K Sized Subarray Maximum (GeeksforGeeks - Medium)
 *
 * Given an array arr[] and an integer k, find the maximum element for each
 * contiguous subarray of size k.
 */
public class Solution {

    // Uses a monotonic decreasing deque of indices.
    public static List<Integer> maxOfSubarrays(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) {
            return result;
        }

        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < arr.length; i++) {
            // Remove indices that are out of the current window.
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Maintain decreasing order in deque.
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                result.add(arr[dq.peekFirst()]);
            }
        }
        return result;
    }

    private static void check(String name, List<Integer> actual, List<Integer> expected) {
        if (actual.equals(expected)) {
            System.out.println("PASS: " + name + " -> " + actual);
        } else {
            System.out.println("FAIL: " + name + " -> expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check("Example 1",
                maxOfSubarrays(new int[]{1, 2, 3, 1, 4, 5, 2, 3, 6}, 3),
                Arrays.asList(3, 3, 4, 5, 5, 5, 6));

        check("Window size 1",
                maxOfSubarrays(new int[]{5, 1, 3}, 1),
                Arrays.asList(5, 1, 3));

        check("Window equals length",
                maxOfSubarrays(new int[]{8, 5, 10, 7}, 4),
                Arrays.asList(10));
    }
}
