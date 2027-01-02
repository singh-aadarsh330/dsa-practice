# Add binary strings

Scan the strings from right to left, append the low bit of each sum, and propagate carry. Reverse the accumulated string at the end.

O(max(a, b)) time and space for input lengths `a` and `b`. The current implementation preserves any leading padding produced by the input.

[Java source](Solution.java)

[Back to Binary Strings](../README.md)
