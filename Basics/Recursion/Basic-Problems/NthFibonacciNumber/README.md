# Nth Fibonacci Number

[![Difficulty](https://img.shields.io/badge/Difficulty-Easy-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Compute the nth Fibonacci number iteratively in O(n) time and O(1) space.

## Problem
Given a non-negative integer `n`, find the `n`th Fibonacci number where:
- `F(0) = 0`
- `F(1) = 1`
- `F(n) = F(n - 1) + F(n - 2)` for `n >= 2`

**Example:**
```
Input: n = 5
Output: 5
Explanation: Sequence is 0, 1, 1, 2, 3, 5.
```

## Approach
Instead of naive recursion (which takes exponential time due to overlapping subproblems), iterate from `2` to `n` while keeping only the previous two Fibonacci values (`prev2` and `prev1`). Update them at each step modulo $10^9 + 7$.

## Complexity
- Time: O(n)
- Space: O(1)

## Edge Cases
- `n = 0` returns `0`.
- `n = 1` returns `1`.
- Large values of `n` are handled modulo $10^9 + 7$ to avoid integer overflow.

[Back to parent folder](../README.md)
