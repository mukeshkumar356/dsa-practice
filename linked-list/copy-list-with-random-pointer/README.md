# Copy List with Random Pointer

**Topic:** Linked List
**Difficulty:** Medium

## Problem

Each node of a linked list has a `next` pointer and a `random` pointer that may point to any node in the list or to `null`. Return a deep copy of the list: all new nodes, with `next`/`random` pointing only to new nodes.

**Example**
```
Input:  [[7,null],[13,0],[11,4],[10,2],[1,0]]   (value, random index)
Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]   (a fully separate copy)
```

## Approach

1. Walk the list once, creating a clone of every node and storing `original -> clone` in a hash map.
2. Walk again; for each original, set `clone.next` and `clone.random` to the clones of the original's `next` and `random`.
3. Mapping `null -> null` removes the need for null checks.

## Complexity

- **Time:** `O(n)`
- **Space:** `O(n)` for the map
