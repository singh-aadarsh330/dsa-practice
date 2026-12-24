# Rotate by 90 Degree

[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Rotate a square matrix 90 degrees anti-clockwise in-place using transpose and column reversal.

## Problem
Given a square matrix `mat[][]` of size `n x n`, rotate it by 90 degrees in the anti-clockwise direction without using any extra matrix space.

Example:
- Input: `[[1, 2, 3], [4, 5, 6], [7, 8, 9]]`
- Output: `[[3, 6, 9], [2, 5, 8], [1, 4, 7]]`

## Approach
1. Transpose the matrix in-place by swapping `mat[i][j]` with `mat[j][i]` for all `j > i`.
2. Reverse each column from top to bottom.

This maps every element at `(i, j)` to `(n - 1 - j, i)`, which is a 90-degree anti-clockwise rotation.

## Complexity
- Time: O(n^2)
- Space: O(1)

## Edge Cases
- `1 x 1` matrix stays unchanged.
- `2 x 2` matrix swaps all corners properly.

[Back to parent folder](../README.md)
