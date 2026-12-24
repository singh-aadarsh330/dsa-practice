# K Sized Subarray Maximum

[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Find the maximum element in every contiguous subarray of size k using a monotonic deque.

## Problem
Given an integer array `arr[]` and an integer `k`, return a list containing the maximum element for each contiguous subarray of size `k`.

Example:
- Input: `arr = [1, 2, 3, 1, 4, 5, 2, 3, 6]`, `k = 3`
- Output: `[3, 3, 4, 5, 5, 5, 6]`

## Approach
Maintain a deque storing array indices in strictly decreasing order of their values. For each index `i`, evict out-of-window indices from the front and smaller-or-equal elements from the back before pushing `i`. Once `i >= k - 1`, the front of the deque holds the maximum for the current window.

## Complexity
- Time: O(n)
- Space: O(k)

## Edge Cases
- `k == 1` returns all elements as-is.
- `k == arr.length` returns a single-element list containing the global maximum.

[Back to parent folder](../README.md)
