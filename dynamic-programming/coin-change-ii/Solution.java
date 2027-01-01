/**
 * Coin Change II: given coin denominations and an amount, return the number of
 * distinct combinations (order does not matter) that sum to the amount. Each
 * coin can be used an unlimited number of times. Return 0 if impossible.
 *
 * Approach: unbounded-knapsack counting DP with a 1D array. ways[a] is the
 * number of combinations making amount a. Iterate coins in the OUTER loop and
 * amounts in the inner loop (ascending), so each combination is counted once
 * in a fixed coin order (swapping the loops would count permutations).
 * ways[0] = 1 (the empty combination).
 *
 * Time complexity:  O(n * amount), n = number of coin types
 * Space complexity: O(amount)
 */
public class Solution {
    public int change(int amount, int[] coins) {
        int[] ways = new int[amount + 1];
        ways[0] = 1;
        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                ways[a] += ways[a - coin];
            }
        }
        return ways[amount];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.change(5, new int[]{1, 2, 5}), 4);
        check(s.change(3, new int[]{2}), 0);
        check(s.change(10, new int[]{10}), 1);
        check(s.change(0, new int[]{7}), 1);   // edge: amount 0 -> empty combination
        check(s.change(500, new int[]{3, 5, 7, 8, 9, 10, 11}), 35502874);
        System.out.println("All tests passed");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("expected " + expected + " but got " + actual);
        System.out.println("OK " + actual);
    }
}
