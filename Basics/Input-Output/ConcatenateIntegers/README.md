# Concatenate Integers

[![Difficulty](https://img.shields.io/badge/Difficulty-Basic-green?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Concatenate two integers `a` and `b` side by side without a space.

## Problem
Given two integers `a` and `b`, print or return them concatenated directly together (`ab`).

**Example:**
- Input: `a = 5, b = 6`
- Output: `56`

## Approach
Convert the first integer using `String.valueOf(a)` and concatenate `b` using the `+` operator so Java performs string concatenation rather than numeric addition.

## Complexity
- Time: O(d1 + d2), where `d1` and `d2` are the digit counts of `a` and `b`
- Space: O(d1 + d2)

## Edge Cases
- Leading zero when `a = 0` (e.g., `0` and `7` produces `"07"`).
- Multi-digit integers.

[Back to parent folder](../README.md)
