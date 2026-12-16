# N-Queens

**Topic:** Backtracking
**Difficulty:** Hard

## Problem

Place `n` queens on an `n x n` chessboard so that no two queens attack each other. Return all distinct solutions, where each board is a list of strings using `'Q'` for a queen and `'.'` for an empty square.

**Example**
```
Input: n = 4
Output: [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
```

## Approach

Backtracking, one queen per row:

1. For the current row, try every column.
2. A square is safe if its column, its `/` diagonal (`row + col`) and its `\` diagonal (`row - col + n - 1`) are all free. Three boolean arrays give an O(1) check.
3. Place the queen, recurse into the next row, then undo the placement.
4. When `row == n`, every row has a queen: build the board and record it.

## Complexity

- **Time:** `O(n!)` - far fewer than `n^n` thanks to pruning (plus `O(n^2)` per solution to draw the board)
- **Space:** `O(n)` recursion depth and tracking arrays, excluding the output
