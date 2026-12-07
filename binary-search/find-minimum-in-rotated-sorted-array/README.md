# Find Minimum in Rotated Sorted Array

**Topic:** Binary Search
**Difficulty:** Medium

## Problem

A sorted array of unique integers was rotated between 1 and `n` times. Return its minimum element in `O(log n)` time.

**Example**
```
nums = [3,4,5,1,2]       ->  1
nums = [4,5,6,7,0,1,2]   ->  0
nums = [11,13,15,17]     ->  11
```

## Approach

Binary search with `lo`/`hi`. Compare `nums[mid]` to `nums[hi]`:
- `nums[mid] > nums[hi]`: the drop (minimum) is to the right of `mid`, so `lo = mid + 1`.
- otherwise: the right half is sorted, so the minimum is at `mid` or left of it, so `hi = mid`.

When `lo == hi` that index holds the minimum.

## Complexity

- **Time:** `O(log n)`
- **Space:** `O(1)`
