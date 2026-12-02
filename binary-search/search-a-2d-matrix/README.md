# Search a 2D Matrix

**Topic:** Binary Search
**Difficulty:** Medium

## Problem

Given an `m x n` matrix where each row is sorted ascending and the first element of each row is greater than the last element of the previous row, return `true` if `target` is in the matrix.

**Example**
```
matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3   ->  true
matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13  ->  false
```

## Approach

Because of the row-ordering guarantee, the matrix read row by row is one sorted array of `m*n` elements. Run a standard binary search over indices `0..m*n-1`, mapping `mid` to `matrix[mid / n][mid % n]`.

## Complexity

- **Time:** `O(log(m*n))`
- **Space:** `O(1)`
