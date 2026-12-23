# Spiral Matrix

**Topic:** Arrays & Hashing
**Difficulty:** Medium

## Problem

Given an `m x n` matrix, return all elements of the matrix in spiral order.

**Example**
```
Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]
```

## Approach

Keep four boundaries (`top`, `bottom`, `left`, `right`). Traverse the top row, right column, bottom row and left column of the current layer, shrinking the matching boundary after each edge. The bottom and left edges are only walked if the boundaries have not crossed, which avoids duplicates when one row or column remains.

## Complexity

- **Time:** `O(m * n)`
- **Space:** `O(1)` extra, excluding the output
