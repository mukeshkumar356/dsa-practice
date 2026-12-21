import java.util.HashMap;
import java.util.Map;

/**
 * Given a binary array nums, return the maximum length of a contiguous
 * subarray that contains an equal number of 0s and 1s.
 *
 * Approach: treat every 0 as -1 and keep a running prefix sum. A subarray
 * has equal 0s and 1s exactly when its sum is 0, i.e. when two prefix sums
 * are equal. Store the FIRST index at which each prefix value appears in a
 * hashmap; when the same prefix shows up again at index i, the subarray
 * between the two positions is balanced and has length i - firstIndex.
 * The map starts with {0: -1} so balanced subarrays starting at index 0
 * are counted.
 *
 * Time complexity:  O(n) - single pass, O(1) average hashmap operations
 * Space complexity: O(n) - at most n + 1 distinct prefix values
 */
public class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);

        int prefix = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i] == 1 ? 1 : -1;
            Integer first = firstSeen.get(prefix);
            if (first == null) {
                firstSeen.put(prefix, i);
            } else {
                best = Math.max(best, i - first);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.findMaxLength(new int[]{0, 1}));                   // 2
        System.out.println(s.findMaxLength(new int[]{0, 1, 0}));                // 2
        System.out.println(s.findMaxLength(new int[]{0, 0, 1, 0, 0, 0, 1, 1})); // 6
        System.out.println(s.findMaxLength(new int[]{1, 1, 1}));                // 0 (no balanced subarray)
        System.out.println(s.findMaxLength(new int[]{1}));                      // 0 (single element)
    }
}
