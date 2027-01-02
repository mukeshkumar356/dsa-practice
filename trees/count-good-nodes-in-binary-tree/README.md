# Count Good Nodes in Binary Tree

**Topic:** Trees (DFS)
**Difficulty:** Medium

## Problem

In a binary tree, a node `X` is *good* if on the path from the root to `X` there are no nodes with a value greater than `X`. Return the number of good nodes.

**Example**
```
root = [3,1,4,3,null,1,5]  ->  4
root = [3,3,null,4,2]      ->  3
```

## Approach

DFS passing down the maximum value seen along the path. A node is good if its value is at least that maximum; the updated maximum is passed to both children.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(h)` for the recursion stack
