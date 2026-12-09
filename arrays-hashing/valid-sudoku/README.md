# Valid Sudoku

**Topic:** Arrays & Hashing
**Difficulty:** Medium

## Problem

Determine if a 9x9 Sudoku board is valid. Only filled cells need to be validated: each row, each column, and each of the nine 3x3 sub-boxes must contain the digits `1-9` without repetition. Empty cells are `'.'`. The board does not have to be solvable.

**Example**
```
Input: a board whose first column holds two 8s
Output: false
```

## Approach

Scan the board once, keeping a bitmask of digits already seen for every row, column and 3x3 box (box index `(r/3)*3 + c/3`). For each filled cell, if its bit is already set in any of the three masks the board is invalid; otherwise set the bit in all three.

## Complexity

- **Time:** `O(1)` — fixed 81 cells (`O(n^2)` for an `n x n` board)
- **Space:** `O(1)` — 27 integer masks
