# Kth smallest in a sorted matrix

For a nonempty rectangular matrix sorted across rows and down columns, binary-search the value range. Count entries at most the candidate with a top-right staircase scan. Duplicate entries contribute individually to the rank.

O((r + c) log R) time and O(1) extra space for `r` rows, `c` columns, and a value range of size `R`. Use a valid one-based `k`.

[Java source](Solution.java)

[Back to Search in two dimensions](../README.md)
