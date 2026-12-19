# Add Two Numbers

**Topic:** Linked List
**Difficulty:** Medium

## Problem

Two non-empty linked lists represent two non-negative integers, with digits stored in reverse order (one digit per node). Add the two numbers and return the sum as a linked list in the same format.

**Example**
```
Input:  l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]        (342 + 465 = 807)
```

## Approach

1. Walk both lists together, like grade-school addition from the least significant digit.
2. At each step, `sum = carry + l1.val + l2.val` (missing nodes count as 0). Append a node with `sum % 10` and set `carry = sum / 10`.
3. Keep looping while either list has nodes left **or** a carry remains, so a final carry (e.g. `5 + 5 = 10`) produces an extra node.
4. A dummy head plus a tail pointer avoids special-casing the first node.

## Complexity

- **Time:** `O(max(m, n))`
- **Space:** `O(1)` extra (output list excluded)
