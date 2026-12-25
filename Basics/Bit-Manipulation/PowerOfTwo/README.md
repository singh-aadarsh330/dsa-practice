# Power of 2

[![Difficulty](https://img.shields.io/badge/Difficulty-Easy-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Check whether a given integer is a power of 2 using bit manipulation in O(1) time.

## Problem
Given a non-negative integer `n`, determine whether `n` is a power of 2. Return `true` if there exists an integer `x >= 0` such that $n = 2^x$, otherwise return `false`.

**Example:**
```
Input: n = 8
Output: true (2^3 = 8)

Input: n = 98
Output: false
```

## Approach
A power of 2 has **exactly one** set bit (`1`) in its binary representation. Subtracting `1` flips that single set bit to `0` and all trailing zeros to `1`. Therefore, for any `n > 0`:
- `n & (n - 1) == 0` if and only if `n` is a power of 2.

## Complexity
- Time: O(1)
- Space: O(1)

## Edge Cases
- `n = 0` is not a power of 2 (`n > 0` check handles this).
- `n = 1` is a power of 2 ($2^0 = 1$).
- Negative numbers return `false`.

[Back to parent folder](../README.md)
