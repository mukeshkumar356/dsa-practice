# Surrounded Regions

**Topic:** Graphs (DFS / Flood Fill)
**Difficulty:** Medium

## Problem

Given an `m x n` board containing `'X'` and `'O'`, capture all regions of `'O'` that are completely surrounded by `'X'` by flipping them to `'X'`. An `'O'` on the border, or connected to a border `'O'`, is never captured.

**Example**
```
Input:  XXXX      Output: XXXX
        XOOX              XXXX
        XXOX              XXXX
        XOXX              XOXX
```

## Approach

Work backwards: find the `'O'` cells that are safe.

1. DFS from every border `'O'`, marking all reachable `'O'` cells as `'#'`.
2. Sweep the board: remaining `'O'` -> `'X'` (captured), `'#'` -> `'O'` (restored).

## Complexity

- **Time:** `O(m * n)`
- **Space:** `O(m * n)` worst-case recursion depth
