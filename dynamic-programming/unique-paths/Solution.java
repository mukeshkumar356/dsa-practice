/**
 * Unique Paths: a robot starts at the top-left of an m x n grid and may only
 * move right or down. Return the number of distinct paths to the bottom-right.
 *
 * Approach: DP. paths[i][j] = paths[i-1][j] + paths[i][j-1] (arrive from above
 * or from the left); the first row and column each have exactly one path.
 * Rolling a single row of length n is enough: dp[j] += dp[j-1], where dp[j]
 * before the update holds the value from the row above.
 *
 * Time complexity:  O(m * n)
 * Space complexity: O(n) - one rolling row
 */
public class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        java.util.Arrays.fill(dp, 1); // first row: only one way to reach each cell
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1]; // from above (old dp[j]) + from left (dp[j-1])
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {{3, 7}, {3, 2}, {1, 1}, {1, 10}, {10, 1}, {3, 3}, {23, 12}};
        int[] expected = {28, 3, 1, 1, 1, 6, 193536720};
        for (int i = 0; i < tests.length; i++) {
            int got = s.uniquePaths(tests[i][0], tests[i][1]);
            System.out.println((got == expected[i] ? "PASS" : "FAIL")
                + " got=" + got + " expected=" + expected[i]);
        }
    }
}
