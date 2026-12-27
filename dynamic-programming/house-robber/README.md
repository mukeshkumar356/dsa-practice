# House Robber

**Topic:** Dynamic Programming
**Difficulty:** Medium

## Problem

Given an array `nums` where `nums[i]` is the money in house `i`, return the maximum amount you can rob without robbing two adjacent houses.

**Example**
```
[2,7,9,3,1]  ->  12   (rob houses 0, 2, 4)
```

## Approach

At each house either skip it or rob it: `best[i] = max(best[i-1], best[i-2] + nums[i])`. Only the previous two values matter, so they are kept in two variables.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(1)`
