# Jump Game II

**Topic:** Greedy
**Difficulty:** Medium

## Problem

Given an array `nums` where `nums[i]` is the maximum jump length from index `i`, return the minimum number of jumps needed to reach the last index. The last index is guaranteed to be reachable.

**Example**
```
Input: nums = [2, 3, 1, 1, 4]
Output: 2
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
```

## Approach

- Think of it as BFS by levels: all indices reachable with `k` jumps form level `k`.
- Scan left to right, tracking `farthest`, the furthest index reachable with one more jump from anything seen so far.
- When the scan reaches `curEnd` (the end of the current level), a jump is unavoidable: increment the counter and set `curEnd = farthest`.
- Stop before the last index, since reaching it needs no further jump.

## Complexity

- **Time:** `O(n)` — single pass
- **Space:** `O(1)` — a few counters
