# Valid Palindrome

**Topic:** Strings
**Difficulty:** Easy

## Problem

A phrase is a palindrome if, after lowercasing and removing all non-alphanumeric characters, it reads the same forward and backward. Given a string `s`, return `true` if it is a palindrome.

**Example**
```
Input: s = "A man, a plan, a canal: Panama"
Output: true
```

## Approach

Two pointers from both ends. Skip non-alphanumeric characters on each side, compare the lowercase characters, then move inward. No cleaned copy of the string is needed.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(1)`
