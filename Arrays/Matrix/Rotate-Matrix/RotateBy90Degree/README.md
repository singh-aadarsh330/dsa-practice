# Rotate a matrix 90° counterclockwise

> **Try it** · `[[1, 2], [3, 4]]` → `[[2, 4], [1, 3]]`.

**Approach.** Transpose the square matrix, then reverse each column in place. The built-in examples cover 1 × 1, 2 × 2, and 3 × 3 matrices.

**Complexity.** O(n²) time and O(1) extra space for an n × n matrix.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Rotate Matrix](../README.md)
