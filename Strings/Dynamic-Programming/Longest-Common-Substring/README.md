# Longest common substring

> **Try it** · `"ABCD"` and `"XBCY"` → `2` for `"BC"`.

**Approach.** Use dynamic programming to track the length of the matching suffix ending at each character pair. Reset on a mismatch and track the longest observed match.

**Complexity.** O(a × b) time and O(b) extra space for input lengths `a` and `b`.

[Java source](Solution.java)

[Back to Dynamic Programming](../README.md)
