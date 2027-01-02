# Sort an alternating linked list

> **Try it** · Try `[1, 8, 3, 6, 5]` in a harness. The sorted target is `[1, 3, 5, 6, 8]`, which requires merging the ascending runs.

**Approach.** The checked-in attempt detaches selected nodes, reverses that sequence, and appends it. Two sorted subsequences generally need a merge to produce a single sorted list.

**Implementation note.** This file is a work in progress. Its node deletion rescans the list, so the current implementation can take quadratic time.

[Java source](Solution.java)

[Back to Sorting](../README.md)
