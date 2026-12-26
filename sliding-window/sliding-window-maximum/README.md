# Sliding Window Maximum

**Topic:** Sliding Window
**Difficulty:** Hard

## Problem

Given an integer array `nums` and a window size `k`, the window slides from the far left of the array to the far right, one position at a time. Return an array containing the maximum value of each window.

**Example**
```
Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
```

## Approach

Keep a deque of indices whose values are strictly decreasing from front to back, so the front is always the maximum of the current window. For each new index `i`:

1. Remove the front if its index has left the window (`<= i - k`).
2. Pop from the back while the back value is `<= nums[i]` — those elements can never be a maximum while `nums[i]` is in the window.
3. Push `i`.
4. Once `i >= k - 1`, the front of the deque is the answer for that window.

## Complexity

- **Time:** `O(n)` — each index is pushed and popped at most once
- **Space:** `O(k)` — the deque holds at most `k` indices (output excluded)
