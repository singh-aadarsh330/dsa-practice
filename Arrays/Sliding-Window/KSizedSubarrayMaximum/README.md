# Maximum of each size-k window

> **Try it** · `[1, 2, 3, 1, 4, 5, 2, 3, 6]` with `k = 3` → `[3, 3, 4, 5, 5, 5, 6]`.

**Approach.** Keep indices in a decreasing deque. Expire indices that leave the window and remove smaller or equal values from the tail. The front holds the current maximum.

**Complexity.** O(n) time and O(k) extra space excluding the result. Invalid window sizes return an empty list.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Sliding Window](../README.md)
