# Sort an Array

**Topic:** Sorting
**Difficulty:** Medium

## Problem

Given an array of integers `nums`, sort it in ascending order and return it, without using any built-in sorting function, in `O(n log n)` time.

**Example**
```
Input:  [5, 1, 1, 2, 0, 0]
Output: [0, 0, 1, 1, 2, 5]
```

## Approach

Top-down merge sort:
1. Split the range in half and recursively sort each half.
2. Merge the two sorted halves into a shared buffer, always taking the smaller front element (the left one on ties, which keeps the sort stable), then copy back.

Merge sort guarantees `O(n log n)` even on adversarial inputs, unlike quicksort with a bad pivot.

## Complexity

- **Time:** `O(n log n)` in all cases
- **Space:** `O(n)` buffer plus `O(log n)` recursion stack
