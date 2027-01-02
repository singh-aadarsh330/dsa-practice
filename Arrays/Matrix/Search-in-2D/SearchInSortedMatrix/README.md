# Search a row- and column-sorted matrix

Start at the top right. Move left when the current value exceeds the target, or down when the current value is smaller. The method returns `false` for a null or empty matrix.

O(r + c) time and O(1) extra space.

[Java source](Solution.java)

[Back to Search in two dimensions](../README.md)
