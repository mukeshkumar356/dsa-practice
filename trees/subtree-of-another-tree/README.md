# Subtree of Another Tree

**Topic:** Trees (DFS)
**Difficulty:** Easy

## Problem

Given the roots of two binary trees `root` and `subRoot`, return `true` if `root` contains a subtree with exactly the same structure and node values as `subRoot`.

**Example**
```
root = [3,4,5,1,2], subRoot = [4,1,2]  ->  true
root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]  ->  false
```

## Approach

DFS over every node of `root`; at each node check whether the tree rooted there is identical to `subRoot` using a recursive "same tree" comparison.

## Complexity

- **Time:** `O(m * n)` where `m`, `n` are the sizes of `root` and `subRoot`
- **Space:** `O(h)` for the recursion stack
