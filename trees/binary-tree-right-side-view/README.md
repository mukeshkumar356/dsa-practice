# Binary Tree Right Side View

**Topic:** Trees (BFS)
**Difficulty:** Medium

## Problem

Given the root of a binary tree, imagine standing on the right side of it. Return the values of the nodes you can see, ordered from top to bottom.

**Example**
```
root = [1,2,3,null,5,null,4]  ->  [1,3,4]
root = [1,null,3]             ->  [1,3]
root = []                     ->  []
```

## Approach

Level-order BFS. On each level, the last node processed is the rightmost one, so record it. Children are enqueued left then right.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(w)` where `w` is the maximum tree width
