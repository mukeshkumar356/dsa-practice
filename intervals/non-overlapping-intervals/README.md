# Non-overlapping Intervals

**Topic:** Intervals
**Difficulty:** Medium

## Problem

Given an array of intervals, return the minimum number of intervals you need to remove so the remaining intervals do not overlap. Intervals that only touch at an endpoint (e.g. `[1,2]` and `[2,3]`) are not overlapping.

**Example**
```
Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1   (remove [1,3])
```

## Approach

This is activity selection: removals = total - maximum number of compatible intervals.
1. Sort intervals by end time.
2. Keep the first interval. For each next interval, if its start `<` the last kept end, it overlaps and is removed; otherwise keep it and update the last end.

Choosing the earliest-ending interval always leaves the most room for the rest, so greedy is optimal.

## Complexity

- **Time:** `O(n log n)`
- **Space:** `O(1)` extra
