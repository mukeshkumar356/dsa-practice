# Palindromic Substrings

**Topic:** Strings
**Difficulty:** Medium

## Problem

Given a string `s`, return the number of palindromic substrings in it. Substrings at different positions count separately, even if their characters are identical.

**Example**
```
Input: s = "aaa"
Output: 6   // "a", "a", "a", "aa", "aa", "aaa"
```

## Approach

Expand around center. A palindrome is centered on a character (odd length) or between two characters (even length), giving `2n - 1` centers. From each center, expand outward while the two ends match; each successful expansion is one more palindrome.

## Complexity

- **Time:** `O(n^2)`
- **Space:** `O(1)`
