# Evaluate Formulae

[![Difficulty](https://img.shields.io/badge/Difficulty-Basic-green?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Evaluate the arithmetic expression `((a + b) / c) + d` using integer division.

## Problem
Given four integers `a`, `b`, `c`, and `d`, compute the value of `((a + b) / c) + d` where `/` denotes integer division.

**Example:**
- Input: `a = 10, b = 4, c = 7, d = 9`
- Output: `11`
- Explanation: `(10 + 4) / 7 + 9 = 14 / 7 + 9 = 2 + 9 = 11`.

## Approach
Compute the sum `a + b`, perform integer division by `c`, and add `d`. Java evaluates the parenthesized sub-expressions from inside out.

## Complexity
- Time: O(1)
- Space: O(1)

## Edge Cases
- Negative numerator values (Java truncates integer division toward zero).
- Zero numerator (`a + b == 0`).

[Back to parent folder](../README.md)
