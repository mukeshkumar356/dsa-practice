# K Closest Points to Origin

**Topic:** Heap
**Difficulty:** Medium

## Problem

Given an array of `points` where `points[i] = [x, y]` and an integer `k`, return the `k` points closest to the origin `(0, 0)` by Euclidean distance. The answer may be in any order.

**Example**
```
Input:  points = [[3,3],[5,-1],[-2,4]], k = 2
Output: [[3,3],[-2,4]]
```

## Approach

Maintain a max-heap (ordered by squared distance) holding at most `k` points. Push each point; when the heap exceeds `k`, pop the farthest. The `k` points left are the closest. Squared distance skips `sqrt` and keeps the ordering; `long` math prevents overflow.

## Complexity

- **Time:** `O(n log k)`
- **Space:** `O(k)`
