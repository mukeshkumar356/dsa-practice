# Last Stone Weight

**Topic:** Heap
**Difficulty:** Easy

## Problem

Given an array `stones` of positive weights, repeatedly take the two heaviest stones and smash them together. If equal, both are destroyed; otherwise the heavier one is left with weight `y - x`. Return the weight of the last remaining stone, or `0` if none remain.

**Example**
```
Input:  stones = [2,7,4,1,8,1]
Output: 1
```

## Approach

Store all stones in a max-heap. While at least two remain, pop the two largest `y >= x` and push `y - x` back if it is non-zero. The heap's last element (or 0) is the answer.

## Complexity

- **Time:** `O(n log n)`
- **Space:** `O(n)`
