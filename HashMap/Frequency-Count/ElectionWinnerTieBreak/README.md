# Election winner with a tie-break

> **Try it** · `["Ada", "Lin", "Lin", "Ada"]` → `"Ada"`.

**Approach.** Count votes in a `HashMap`. Update the current winner when a candidate takes the lead or ties and has a lexicographically smaller name.

**Complexity.** O(n) expected map operations and O(u) map entries for `u` distinct candidates, plus string hashing and comparison costs.

[Java source](Solution.java)

[Back to Frequency Count](../README.md)
