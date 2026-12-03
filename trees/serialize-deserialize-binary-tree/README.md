# Serialize and Deserialize Binary Tree

**Topic:** Trees
**Difficulty:** Hard

## Problem

Design an algorithm to serialize a binary tree to a string and deserialize that string back to the original tree structure.

**Example**
```
root = [1,2,3,null,null,4,5]  ->  "1,2,#,#,3,4,#,#,5,#,#,"  ->  same tree
```

## Approach

Preorder DFS with an explicit `#` marker for each null child. Because nulls are recorded, the preorder sequence uniquely identifies the tree. Deserialization consumes tokens in the same order: a `#` yields `null`, otherwise build a node and recurse for its left, then right, subtree.

## Complexity

- **Time:** `O(n)` for each of serialize / deserialize
- **Space:** `O(n)` for the output, plus `O(h)` recursion stack
