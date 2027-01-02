# Allocate minimum pages

> **Try it** · `[12, 34, 67, 90]` with two students → `113`.

**Approach.** Assign contiguous runs of books to students while minimizing the largest page total. Binary-search a candidate limit and greedily count the number of students it requires.

**Complexity.** O(n log(S + 1)) time and O(1) extra space for total page count `S`. The method returns `-1` if there are more students than books.

[Java source](Solution.java) · Run `javac Solution.java` and then `java Solution` in this folder.

[Back to Binary Search on Answer](../README.md)
