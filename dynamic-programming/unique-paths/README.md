# Unique Paths

**Topic:** Dynamic Programming (2D grid)
**Difficulty:** Medium

## Problem

A robot sits at the top-left of an `m x n` grid and can only move right or down. Return the number of distinct paths to the bottom-right corner.

**Example**
```
m = 3, n = 7  ->  28
m = 3, n = 2  ->  3
```

## Approach

Each cell is reached from above or from the left, so `paths[i][j] = paths[i-1][j] + paths[i][j-1]`. The first row and column have one path each. Only the previous row is needed, so a single array is updated in place: `dp[j] += dp[j-1]`.

## Complexity

- **Time:** `O(m * n)`
- **Space:** `O(n)`
