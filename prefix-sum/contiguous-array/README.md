# Contiguous Array

**Topic:** Prefix Sum
**Difficulty:** Medium

## Problem

Given a binary array `nums`, return the maximum length of a contiguous subarray with an equal number of `0`s and `1`s.

**Example**
```
Input: nums = [0,0,1,0,0,0,1,1]
Output: 6   ([1,0,0,0,1,1])
```

## Approach

Treat every `0` as `-1` and track a running prefix sum. A subarray is balanced exactly when its sum is `0`, which means two prefix sums are equal. Store the first index where each prefix value appears; when a value repeats at index `i`, the subarray between the two positions is balanced and has length `i - firstIndex`. The map starts with `{0: -1}` so balanced subarrays beginning at index 0 are counted.

## Complexity

- **Time:** `O(n)` — single pass
- **Space:** `O(n)` — up to n + 1 distinct prefix values
