# Vowel or Not

[![Difficulty](https://img.shields.io/badge/Difficulty-Basic-green?style=flat-square)](.)
[![Language](https://img.shields.io/badge/Language-Java-red?style=flat-square)](.)

> Determine whether a given English letter is a vowel or a consonant.

## Problem
Given an English alphabet character `c`, return `"YES"` if it is a vowel (`a, e, i, o, u` in either case), otherwise return `"NO"`.

**Example:**
- Input: `c = 'a'`
- Output: `YES`

## Approach
Convert `c` to lowercase with `Character.toLowerCase(c)` and check equality against `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

## Complexity
- Time: O(1)
- Space: O(1)

## Edge Cases
- Both uppercase and lowercase vowels.
- Consonants in either case.

[Back to parent folder](../README.md)
