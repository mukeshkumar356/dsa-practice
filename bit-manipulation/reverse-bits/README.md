# Reverse Bits

**Topic:** Bit Manipulation
**Difficulty:** Easy

## Problem

Reverse the bits of a 32-bit unsigned integer and return the result.

**Example**
```
00000010100101000001111010011100  ->  00111001011110000010100101000000
```

## Approach

Repeat 32 times: shift the result left by one, OR in the lowest bit of `n`, then shift `n` right with the unsigned shift `>>>` so the sign bit is not propagated.

## Complexity

- **Time:** `O(1)` (32 iterations)
- **Space:** `O(1)`
