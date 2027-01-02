# Common elements in three sorted lists

> **Try it** · `[1, 2, 2]`, `[2, 3]`, `[2, 2, 4]` → `[2]`.

**Approach.** Scan three sorted lists with advancing indices. Record each shared value once, skip duplicate runs after a match, and return `[-1]` if there are no matches.

**Complexity.** O(a + b + c) time with constant-time list indexing and O(1) extra space excluding the result. For example, `[1, 2, 2]`, `[2, 3]`, and `[2, 2, 4]` return `[2]`.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Two Pointer](../README.md)
