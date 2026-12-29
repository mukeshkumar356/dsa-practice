# Number of 1 Bits

**Topic:** Bit Manipulation
**Difficulty:** Easy

## Problem

Given a 32-bit unsigned integer, return the number of `1` bits it has (its Hamming weight).

**Example**
```
n = 11 (1011)  ->  3
n = 128        ->  1
```

## Approach

Brian Kernighan's trick: `n & (n - 1)` clears the lowest set bit. Repeat until `n` is 0, counting iterations. Each iteration removes exactly one set bit, so the loop runs once per `1` bit.

## Complexity

- **Time:** `O(k)`, k = number of set bits (at most 32)
- **Space:** `O(1)`
