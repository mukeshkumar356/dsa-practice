# Pow(x, n)

**Topic:** Recursion
**Difficulty:** Medium

## Problem

Implement `pow(x, n)`, which calculates `x` raised to the power `n`. `n` is a 32-bit signed integer and may be negative.

**Example**
```
Input: x = 2.0, n = -2
Output: 0.25
```

## Approach

Exponentiation by squaring: compute `half = pow(x, n/2)` once, then the result is `half * half` (even `n`) or `half * half * x` (odd `n`). For negative `n`, compute with `|n|` and return the reciprocal. `n` is widened to `long` first so `Integer.MIN_VALUE` doesn't overflow when negated.

## Complexity

- **Time:** `O(log |n|)`
- **Space:** `O(log |n|)` recursion depth
