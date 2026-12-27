/**
 * House Robber: given an array nums where nums[i] is the money in house i,
 * return the maximum amount you can rob without robbing two adjacent houses.
 *
 * Approach: DP with two rolling values. At house i, either skip it (keep the
 * best so far) or rob it (best up to i-2 plus nums[i]):
 *   best[i] = max(best[i-1], best[i-2] + nums[i])
 * Only the last two values are needed, so we keep them in variables.
 *
 * Time complexity:  O(n) - single pass
 * Space complexity: O(1) - two running variables
 */
public class Solution {
    public int rob(int[] nums) {
        int prev2 = 0; // best up to i-2
        int prev1 = 0; // best up to i-1
        for (int money : nums) {
            int cur = Math.max(prev1, prev2 + money);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {
            {1, 2, 3, 1},        // 4  (1 + 3)
            {2, 7, 9, 3, 1},     // 12 (2 + 9 + 1)
            {5},                 // 5  (single house)
            {},                  // 0  (no houses)
            {2, 1, 1, 2},        // 4  (first and last)
        };
        int[] expected = {4, 12, 5, 0, 4};
        for (int i = 0; i < tests.length; i++) {
            int got = s.rob(tests[i]);
            System.out.println((got == expected[i] ? "PASS" : "FAIL")
                + " got=" + got + " expected=" + expected[i]);
        }
    }
}
