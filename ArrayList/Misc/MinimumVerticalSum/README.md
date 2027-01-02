# Minimum vertical sum

> **Try it** · `[[2, 4], [1]]` → `3`. The column totals are `3` and `4`.

**Approach.** Find the smallest column sum of a jagged list. The solution finds the maximum row width, then sums the present entries in each column, skipping rows that end before that index.

**Implementation note.** For `r` rows and maximum width `c`, O(r × c) time and O(1) extra space. Provide at least one entry so a column sum exists.

[Java source](Solution.java)

[Back to Other exercises](../README.md)
