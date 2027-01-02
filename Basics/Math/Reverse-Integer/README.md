# Reverse a signed integer

Peel off decimal digits with remainder and division, then append each to the reversed value. Check the signed 32-bit bounds before multiplying by ten.

O(d) time and O(1) extra space for `d` digits. Returns `0` if the reversed value would overflow.

[Java source](Solution.java)

[Back to Math](../README.md)
