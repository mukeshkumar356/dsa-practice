# Reverse Words in a String

**Topic:** Strings
**Difficulty:** Medium

## Problem

Given a string `s`, reverse the order of the words. Words are separated by one or more spaces. Return a string with the words in reverse order joined by a single space, with no leading or trailing spaces.

**Example**
```
Input: s = "  hello world  "
Output: "world hello"
```

## Approach

Scan from the end of the string. Skip spaces, locate the start of the word ending at the current index, append it to a `StringBuilder` (adding a single space between words), and continue leftward. No `split` or regex needed; extra spaces are handled naturally.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(n)` for the output
