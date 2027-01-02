# Next prime number

> **Try it** · `14` → `17`.

**Approach.** Check successive integers greater than the input and stop at the first prime. Each primality check tests divisors up to the square root. Inputs below 2 return `2`.

**Implementation note.** The number of candidates depends on the prime gap. The current `int` loop assumes ordinary exercise-sized inputs.

[Java source](Solution.java)

[Back to Prime Numbers](../README.md)
