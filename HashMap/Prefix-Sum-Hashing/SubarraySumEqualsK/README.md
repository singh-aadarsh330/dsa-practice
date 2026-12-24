# Subarray Sum Equals K

[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Count the total number of contiguous subarrays whose elements sum to a target value `k` in linear time using prefix sums and a hash map.

## Problem
Given an integer array `nums` and an integer `k`, return the total number of **contiguous** non-empty subarrays whose sum equals `k`. Elements in `nums` may be positive, zero, or negative.

### Worked Example
```text
Input:  nums = [3, 4, 7, 2, -3, 1, 4, 2], k = 7
Output: 4
```
Explanation: The four contiguous subarrays with sum `7` are:
1. `[3, 4]` (indices `0..1`)
2. `[7]` (index `2`)
3. `[7, 2, -3, 1]` (indices `2..5`)
4. `[1, 4, 2]` (indices `5..7`)

## Approach
Maintain a running `currentPrefixSum` as we scan `nums` from left to right, along with a `HashMap<Integer, Integer>` storing how many times each prefix sum has appeared so far.

- For any subarray `nums[i..j]`, its sum is `prefixSum[j] - prefixSum[i - 1]`.
- We want `prefixSum[j] - prefixSum[i - 1] == k`, which is equivalent to `prefixSum[i - 1] == prefixSum[j] - k`.
- At each index `j`, adding `prefixCount.getOrDefault(currentPrefixSum - k, 0)` counts every valid starting point `i` ending at `j` in `O(1)` average time.
- Initializing `prefixCount.put(0, 1)` before the loop accounts for subarrays that start at index `0` where `currentPrefixSum == k`.

Because values can be negative or zero, a sliding window does not work here (expanding or shrinking the window does not change the sum monotonically). Prefix sum hashing handles arbitrary integers cleanly.

## Complexity
- Time: `O(n)` — single pass through `nums` with `O(1)` average hash map lookups and updates.
- Space: `O(n)` — in the worst case all prefix sums are distinct and stored in the hash map.

## Edge Cases
- **Negative numbers and zeros:** Prefix sums can repeat or decrease, so storing counts (not just booleans or first indices) is essential (e.g., `[0, 0, 0]` with `k = 0` gives `6` subarrays).
- **Subarray starting at index 0:** Handled by seeding `{0: 1}` in the map before iterating.
- **Single-element array:** Works for both matching (`[5], k = 5 -> 1`) and non-matching (`[5], k = 3 -> 0`) cases.
- **Empty or null array:** Guarded at the start and returns `0`.

[Back to parent folder](../README.md)
