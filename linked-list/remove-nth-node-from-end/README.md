# Remove Nth Node From End of List

**Topic:** Linked List
**Difficulty:** Medium

## Problem

Given the head of a singly linked list, remove the n-th node from the end of the list and return its head.

**Example**
```
Input:  1 -> 2 -> 3 -> 4 -> 5, n = 2
Output: 1 -> 2 -> 3 -> 5
```

## Approach

1. Add a dummy node before the head so removing the head needs no special case.
2. Move `fast` n+1 steps ahead of `slow`.
3. Advance both until `fast` is null; `slow` is then right before the target.
4. Unlink with `slow.next = slow.next.next`.

## Complexity

- **Time:** `O(L)` (one pass)
- **Space:** `O(1)`
