# Invert Binary Tree

**Topic:** Trees (DFS)
**Difficulty:** Easy

## Problem

Given the root of a binary tree, invert the tree (swap the left and right children of every node) and return its root.

**Example**
```
root = [4,2,7,1,3,6,9]  ->  [4,7,2,9,6,3,1]
root = [2,1,3]          ->  [2,3,1]
root = []               ->  []
```

## Approach

Recursive DFS: invert the left and right subtrees, then swap them. A null node is the base case.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(h)` where `h` is the tree height
