# Nth Fibonacci number

> **Try it** · `F(10)` → `55`.

**Approach.** Compute `F(n)` modulo 1,000,000,007 with two rolling values. Start with `F(0) = 0` and `F(1) = 1`.

**Complexity.** O(n) time and O(1) extra space. The submitted implementation is iterative.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Basic Problems](../README.md)
