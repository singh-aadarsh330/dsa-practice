# Remove all values that repeat

> **Try it** · `1 → 2 → 1 → 3` → `2 → 3`.

**Approach.** Count node values, then use a dummy head and splice out every node whose value occurs more than once. For example, `1 → 2 → 1 → 3` becomes `2 → 3`.

**Complexity.** O(n) expected time and O(u) extra space for `u` distinct values. A judge or local harness supplies `Node` with `data` and `next`.

[Java source](Solution.java)

[Back to Reordering](../README.md)
