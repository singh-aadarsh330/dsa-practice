# Add two decimal strings

> **Try it** · `"00099"` plus `"1"` → `"100"`.

**Approach.** Trim leading zeroes and add digits from right to left, propagating carry across both inputs. The method accepts values too large for Java integer types.

**Implementation note.** Repeatedly prepending to an immutable string takes O(d²) worst-case time for `d` digits. The live result uses O(d) space.

[Java source](Solution.java)

[Back to String Parsing](../README.md)
