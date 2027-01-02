# Count subarrays with sum k

> **Try it** · `[1, 1, 1]` with `k = 2` → `2`.

**Approach.** Track the frequency of previously seen prefix sums. At each position, add the count of `currentPrefixSum - k` before recording the current prefix.

**Complexity.** O(n) expected time and O(n) extra space. The test driver includes negative values, zero, and repeated prefix sums.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Prefix Sum Hashing](../README.md)
