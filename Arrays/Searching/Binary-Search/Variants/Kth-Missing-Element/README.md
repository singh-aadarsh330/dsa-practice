# Kth missing positive number

> **Try it** · `[2, 3, 4, 7, 11]` with `k = 5` → `9`.

**Approach.** Walk positive integers and advance through the sorted input when the next value is present. Once the input is exhausted, use the remaining missing count to compute the answer directly.

**Complexity.** O(n + k) worst-case time and O(1) extra space. The current method assumes a nonempty array of distinct positive integers in increasing order.

[Java source](Solution.java)

[Back to Variants](../README.md)
