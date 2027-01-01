# Coin Change II

**Topic:** Dynamic Programming (unbounded knapsack)
**Difficulty:** Medium

## Problem

Given an integer `amount` and an array `coins` of distinct denominations, return the number of combinations that make up `amount`. You have an infinite supply of each coin. Return `0` if no combination works.

**Example**
```
amount = 5, coins = [1,2,5]  ->  4   (5, 2+2+1, 2+1+1+1, 1+1+1+1+1)
amount = 3, coins = [2]      ->  0
amount = 10, coins = [10]    ->  1
```

## Approach

1D DP where `ways[a]` is the number of combinations summing to `a`, with `ways[0] = 1`. Loop over coins in the outer loop and amounts ascending in the inner loop: `ways[a] += ways[a - coin]`. Coins-outer ensures each combination is counted once rather than as every ordering.

## Complexity

- **Time:** `O(n * amount)`
- **Space:** `O(amount)`
