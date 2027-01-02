# Container with most water

> **Try it** · `[1, 8, 6, 2, 5, 4, 8, 3, 7]` → `49`.

**Approach.** Start with the widest pair and move the pointer at the shorter line inward. Each move considers a narrower candidate that may have a taller limiting line.

**Complexity.** O(n) time and O(1) extra space. The standard sample `[1, 8, 6, 2, 5, 4, 8, 3, 7]` returns `49`.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Two Pointer](../README.md)
