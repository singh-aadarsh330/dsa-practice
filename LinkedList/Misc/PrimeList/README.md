# Replace list values with the nearest prime

> **Try it** · `4 → 6 → 11` → `3 → 5 → 11`.

**Approach.** Visit each node and search outward from its value until a prime is found. When two candidates are equally close, the solution checks the smaller prime first.

**Implementation note.** The list is modified in place. Runtime depends on the candidate distances and trial divisions for each node.

[Java source](Solution.java)

[Back to Other exercises](../README.md)
