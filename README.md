# Data Structures and Algorithms Practice

A Java practice collection organized by problem-solving pattern. The repository currently contains 35 Java implementations across eight topic directories. Some branches contain study notes and examples in Markdown alone. In other branches, the problem README and its implementation sit side by side.

[Browse topics](#topic-map) · [Run an example](#run-an-example) · [Follow a practice path](#suggested-practice-order)

## Topic map

| Topic | Java files | Where to start |
| --- | ---: | --- |
| [ArrayList](ArrayList/README.md) | 1 | Resizable lists and a jagged-list column sum |
| [Arrays](Arrays/README.md) | 8 | Matrix search and rotation, two pointers, window maximums, and heaps |
| [Java fundamentals](Basics/README.md) | 11 | Arithmetic, bit operations, Java methods, and output formatting |
| [HashMap](HashMap/README.md) | 2 | Vote frequencies and prefix-sum counts |
| [Java concepts](Java-Concepts/README.md) | 2 | Core language notes, exceptions, and collections |
| [Linked lists](LinkedList/README.md) | 5 | Cycle notes, pointer rewiring, and digit-list arithmetic |
| [Searching](Searching/README.md) | 1 | Binary-search boundaries, matrix search, and book allocation |
| [Strings](Strings/README.md) | 5 | Digit strings, parsing, substring windows, and dynamic programming |

## Run an example

Install a JDK and work inside one problem directory at a time. Multiple exercises use the class name `Solution`, so compile each example separately.

```sh
cd Arrays/Sliding-Window/KSizedSubarrayMaximum
javac Solution.java
java Solution
```

The first sample prints:

```text
PASS: Example 1 -> [3, 3, 4, 5, 5, 5, 6]
```

The demo also checks a window of size one and a window that spans the entire array. Other exercises expose a method for an online judge or local harness. Some linked-list exercises also expect the judge's node class. Read the problem README before running or adapting a solution.

## Suggested practice order

```mermaid
flowchart LR
    A["Java fundamentals"] --> B["Arrays and strings"]
    B --> C["Two pointers and windows"]
    B --> D["Prefix sums and hashing"]
    C --> E["Binary search and linked lists"]
    D --> E
```

1. Start with [Java fundamentals](Basics/README.md) and [array traversal](Arrays/Traversal/README.md).
2. Compare [two pointers](Arrays/Two-Pointer/README.md), [sliding windows](Arrays/Sliding-Window/README.md), and [prefix sums with hashing](HashMap/Prefix-Sum-Hashing/README.md).
3. Try [binary search on an answer](Searching/Binary-Search-on-Answer/README.md), then work through [string parsing](Strings/String-Parsing/README.md) or [linked-list reordering](LinkedList/Reordering/README.md).

For each exercise, identify what the input guarantees, trace a worked example, and check which values or boundaries can change the result.
