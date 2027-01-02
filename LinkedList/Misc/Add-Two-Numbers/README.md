# Add two numbers stored as lists

> **Try it** · `2 → 4 → 3` plus `5 → 6 → 4` → `7 → 0 → 8`.

**Approach.** Treat each list as decimal digits with the least significant digit first. Walk both lists, propagate carry, and allocate a new digit node for each output position.

**Complexity.** O(a + b) time and O(1) extra space excluding the output list. A judge or local harness supplies `ListNode`.

[Java source](Solution.java)

[Back to Other exercises](../README.md)
