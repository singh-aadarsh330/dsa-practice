import java.util.HashMap;
import java.util.Map;

/**
 * Counts the total number of contiguous subarrays whose sum equals k.
 * Uses the Prefix Sum + HashMap frequency pattern to achieve O(n) time.
 */
public class Solution {

    /**
     * Returns the number of continuous subarrays summing to k.
     *
     * @param nums input integer array (may contain negative numbers and zeros)
     * @param k    target subarray sum
     * @return total count of subarrays with sum equal to k
     */
    public static int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // Maps each prefix sum encountered so far to how many times it has occurred
        Map<Integer, Integer> prefixCount = new HashMap<>();
        // Base case: an empty prefix has sum 0 (handles subarrays starting at index 0)
        prefixCount.put(0, 1);

        int currentPrefixSum = 0;
        int totalSubarrays = 0;

        for (int num : nums) {
            currentPrefixSum += num;

            // If (currentPrefixSum - k) appeared before, each occurrence forms a valid subarray ending here
            int neededPrefix = currentPrefixSum - k;
            totalSubarrays += prefixCount.getOrDefault(neededPrefix, 0);

            // Record the current prefix sum for future indices
            prefixCount.put(currentPrefixSum, prefixCount.getOrDefault(currentPrefixSum, 0) + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) {
        runTest(new int[] {1, 1, 1}, 2, 2);
        runTest(new int[] {1, 2, 3}, 3, 2);
        runTest(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7, 4);
        runTest(new int[] {0, 0, 0}, 0, 6);
        runTest(new int[] {-1, -1, 1}, 0, 1);
        runTest(new int[] {5}, 5, 1);
        runTest(new int[] {5}, 3, 0);
        runTest(new int[] {}, 0, 0);
    }

    private static void runTest(int[] nums, int k, int expected) {
        int actual = subarraySum(nums, k);
        if (actual != expected) {
            throw new AssertionError(
                    "Test failed for k=" + k + ": expected " + expected + ", got " + actual);
        }
        System.out.println("PASS | k=" + k + " | count=" + actual);
    }
}
