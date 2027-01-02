# Reorder a singly linked list

> **Try it** · `1 → 2 → 3 → 4` → `1 → 4 → 2 → 3`.

**Approach.** Find the middle, reverse the second half, and weave it back into the first half. For example, `1 → 2 → 3 → 4` becomes `1 → 4 → 2 → 3`.

**Complexity.** O(n) time and O(1) extra space. A judge or local harness supplies `Node`.

[Java source](Solution.java)

[Back to Reordering](../README.md)
