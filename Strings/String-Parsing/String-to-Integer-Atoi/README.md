# Parse a signed integer

> **Try it** · `"   -42 words"` → `-42`.

**Approach.** Skip leading spaces, read an optional sign, then accumulate digits until the first non-digit. Clamp the result to the signed 32-bit range.

**Complexity.** O(n) time and O(1) extra space. The digit conversion assumes ASCII digits.

[Java source](Solution.java)

[Back to String Parsing](../README.md)
