# Print with New Line

[![Difficulty](https://img.shields.io/badge/Difficulty-Basic-green?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Print each word of a given string on a separate line.

## Problem
Given the string `"Geeks for Geeks"` (or any whitespace-separated string), print each word on a new line.

**Example:**
- Input: `"Geeks for Geeks"`
- Output:
```text
Geeks
for
Geeks
```

## Approach
Trim leading and trailing whitespace, split the string on one or more whitespace characters (`\\s+`), and join the resulting words with newline characters (`\n`) before printing with `System.out.println(...)`.

## Complexity
- Time: O(n), where n is the length of the string.
- Space: O(n), to store the split words and formatted output.

## Edge Cases
- Single-word strings (no spaces).
- Leading, trailing, or multiple consecutive spaces.
- Empty or `null` input strings.

[Back to parent folder](../README.md)
