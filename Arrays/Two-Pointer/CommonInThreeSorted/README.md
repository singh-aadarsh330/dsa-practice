# Common in 3 Sorted Arrays

[![Difficulty](https://img.shields.io/badge/Difficulty-Easy-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Find all distinct common elements in three sorted arrays using three pointers.

## Problem
Given three sorted arrays `arr1`, `arr2`, and `arr3` in non-decreasing order, find all distinct elements that are common to all three arrays. Return them in sorted order, or `[-1]` if no common elements exist.

**Example:**
```
Input:
arr1 = [1, 5, 10, 20, 40, 80]
arr2 = [6, 7, 20, 80, 100]
arr3 = [3, 4, 15, 20, 30, 70, 80, 120]
Output: [20, 80]
```

## Approach
Maintain three pointers `i`, `j`, `k` starting at `0`. At each step:
- If `arr1[i] == arr2[j] == arr3[k]`, add the value to the result and advance all three pointers past any duplicate occurrences of that value.
- Otherwise, advance the pointer pointing to the smallest current value.

Because all arrays are sorted, the smallest element can never match the larger current elements in the other arrays, so skipping it is safe.

## Complexity
- Time: O(n1 + n2 + n3)
- Space: O(1) auxiliary space (excluding output list)

## Edge Cases
- Arrays contain duplicate common elements (only distinct values should be returned).
- No common elements exist (return `[-1]`).
- Negative numbers in the arrays.
- Single-element arrays.

[Back to parent folder](../README.md)
