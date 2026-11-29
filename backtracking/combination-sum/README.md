# Combination Sum

**Topic:** Backtracking
**Difficulty:** Medium

## Problem

Given an array of distinct positive integers `candidates` and a `target`, return all unique combinations of candidates that sum to `target`. The same number may be chosen an unlimited number of times.

**Example**
```
Input: candidates = [2, 3, 6, 7], target = 7
Output: [[2, 2, 3], [7]]
```

## Approach

Backtracking over a sorted candidate array:

1. If the remaining target is `0`, record a copy of the current combination.
2. Loop over candidates from index `start`. If a candidate exceeds the remaining target, stop (sorted order means the rest are larger too).
3. Choose the candidate, recurse with the **same** index (so it can be reused) and the reduced target, then remove it to undo the choice.

Only moving forward from `start` means `[2,3,2]` is never generated alongside `[2,2,3]`, so combinations are unique.

## Complexity

- **Time:** `O(N^(T/M))` worst case, with `T` the target and `M` the smallest candidate
- **Space:** `O(T/M)` recursion depth, excluding the output
