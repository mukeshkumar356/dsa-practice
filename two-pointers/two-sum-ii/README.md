# Two Sum II - Input Array Is Sorted

**Topic:** Two Pointers
**Difficulty:** Medium

## Problem

Given a 1-indexed array `numbers` sorted in non-decreasing order, return the 1-based indices `[index1, index2]` (with `index1 < index2`) of two numbers that add up to `target`. Exactly one solution exists, and the same element cannot be used twice.

**Example**
```
Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
```

## Approach

Place one pointer at each end. If the sum is less than the target, move the left pointer right to increase it; if greater, move the right pointer left to decrease it. Because the array is sorted, each move safely discards an element that cannot be part of the answer.

## Complexity

- **Time:** `O(n)` — each pointer moves at most n steps in total
- **Space:** `O(1)` — only two indices
