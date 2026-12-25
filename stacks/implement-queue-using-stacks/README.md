# Implement Queue using Stacks

**Topic:** Stacks
**Difficulty:** Easy

## Problem

Implement a first-in-first-out (FIFO) queue supporting `push`, `pop`, `peek` and `empty` using only two stacks.

**Example**
```
push(1), push(2)
peek()  -> 1
pop()   -> 1
empty() -> false
```

## Approach

Use an `in` stack for pushes and an `out` stack for pops and peeks.
1. `push(x)` pushes onto `in`.
2. For `pop`/`peek`, if `out` is empty, move all elements from `in` to `out`; this reverses the order so the oldest element is on top.
3. Serve the operation from `out`.

Elements are only transferred when `out` is empty, so each element moves at most once.

## Complexity

- **Time:** amortized `O(1)` per operation
- **Space:** `O(n)` — the two stacks
