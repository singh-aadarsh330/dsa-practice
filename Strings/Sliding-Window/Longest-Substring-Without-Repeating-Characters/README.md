# Longest substring without repeated characters

> **Try it** · `"abcabcbb"` → `3`.

**Approach.** Record each character's last-seen index and move the left edge of the window past a repeated character when needed.

**Complexity.** O(n) expected time and O(u) extra space for `u` distinct Java `char` values.

[Java source](Solution.java)

[Back to Sliding Window](../README.md)
