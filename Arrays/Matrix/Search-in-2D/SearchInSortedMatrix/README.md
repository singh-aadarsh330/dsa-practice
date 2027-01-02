# Search a row- and column-sorted matrix

> **Try it** · Search `[[1, 4], [2, 5]]` for `2` → `true`.

**Approach.** Start at the top right. Move left when the current value exceeds the target, or down when the current value is smaller. The method returns `false` for a null or empty matrix.

**Complexity.** O(r + c) time and O(1) extra space.

[Java source](Solution.java)

[Back to Search in two dimensions](../README.md)
