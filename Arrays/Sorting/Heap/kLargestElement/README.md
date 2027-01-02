# K largest elements

> **Try it** · `[4, 1, 7, 3]` with `k = 2` → `[7, 4]`.

**Approach.** Keep the largest `k` values seen so far in a min-heap. Remove the minimum whenever the heap grows beyond `k`, then drain and reverse the heap to return descending values.

**Implementation note.** For 1 ≤ k ≤ n, O(n log(k + 1)) time and O(k) extra space.

[Java source](Solution.java)

[Back to Heap](../README.md)
