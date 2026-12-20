# Meeting Rooms II

**Topic:** Intervals
**Difficulty:** Medium

## Problem

Given an array of meeting time intervals `[start, end)`, return the minimum number of conference rooms required. A meeting ending at time `t` does not conflict with one starting at `t`.

**Example**
```
Input: intervals = [[0,30],[5,10],[15,20]]
Output: 2
```

## Approach

1. Put all start times and all end times into two separate sorted arrays.
2. Sweep through the starts with a pointer into the ends. If a meeting starts before the earliest unfinished end, it needs a new room; otherwise it reuses the freed room.
3. The peak number of rooms in use is the answer.

## Complexity

- **Time:** `O(n log n)`
- **Space:** `O(n)`
