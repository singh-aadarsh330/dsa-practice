# Power of two

> **Try it** · `16` → `true`, `18` → `false`.

**Approach.** A positive power of two has one set bit. Subtracting 1 and applying bitwise AND clears that bit, so the method tests `n > 0 && (n & (n - 1)) == 0`.

**Complexity.** O(1) time and space for a Java `int`. Zero and negative inputs return `false`.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Bit Manipulation](../README.md)
