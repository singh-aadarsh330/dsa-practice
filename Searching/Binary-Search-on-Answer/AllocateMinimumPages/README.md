# Allocate Minimum Pages

[![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Minimize the maximum number of pages assigned to any student using binary search on the answer.

## Problem
You are given an array `arr[]` where `arr[i]` is the number of pages in the `i`-th book, and an integer `k` representing the number of students. Allocate books in contiguous order such that each student gets at least one book, and minimize the maximum pages assigned to any student. Return `-1` if allocation is impossible.

Example:
- Input: `arr = [12, 34, 67, 90]`, `k = 2`
- Output: `113` (allocation `[12, 34, 67]` and `[90]`)

## Approach
The minimum possible maximum pages lies between `max(arr)` (each student must hold at least the largest book) and `sum(arr)` (one student holds all books). Binary search over this range using a greedy feasibility check that counts how many students are required for a given page limit.

## Complexity
- Time: O(n * log(sum(arr) - max(arr)))
- Space: O(1)

## Edge Cases
- More students than books (`k > arr.length`) returns `-1`.
- Single student gets all books (`sum(arr)`).
- Each student gets one book (`max(arr)`).

[Back to parent folder](../README.md)
