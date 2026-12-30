# Container With Most Water

[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Find two vertical lines that form a container holding the maximum amount of water using two pointers.

## Problem
You are given an integer array `height` of length `n`. There are `n` vertical lines drawn such that the two endpoints of the `i`-th line are `(i, 0)` and `(i, height[i])`.

Find two lines that together with the x-axis form a container, such that the container contains the most water. Return the maximum amount of water a container can store (you may not slant the container).

Example:
- Input: `height = [1, 8, 6, 2, 5, 4, 8, 3, 7]`
- Output: `49`
- Explanation: Lines at index `1` (height `8`) and index `8` (height `7`) give width `8 - 1 = 7` and limiting height `min(8, 7) = 7`, yielding area `7 * 7 = 49`.

## Approach
Place two pointers at the ends of the array (`left = 0`, `right = n - 1`). At each step, the container width is `right - left` and its height is `min(height[left], height[right])`.

Because the width strictly decreases as the pointers move inward, the only way to potentially find a larger area is to increase the limiting (shorter) height. Therefore, advance the pointer at the shorter line inward (`left++` if `height[left] < height[right]`, otherwise `right--`), tracking the maximum area seen.

## Complexity
- Time: O(n)
- Space: O(1)

## Edge Cases
- Arrays with fewer than 2 elements return `0`.
- Zero-height lines contribute `0` area when they are the shorter boundary.
- Strictly increasing, strictly decreasing, or uniform arrays are handled in a single pass.

[Back to parent folder](../README.md)
