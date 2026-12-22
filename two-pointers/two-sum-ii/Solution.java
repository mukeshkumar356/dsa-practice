import java.util.Arrays;

/**
 * Given a 1-indexed array of integers numbers sorted in non-decreasing order,
 * find two numbers that add up to target and return their 1-based indices
 * [index1, index2] with index1 < index2. Exactly one solution is guaranteed,
 * and the same element cannot be used twice.
 *
 * Approach: two pointers. Start with left at the smallest value and right at
 * the largest. If the sum is too small, only moving left rightwards can grow
 * it; if too large, only moving right leftwards can shrink it. Each step
 * discards one element that cannot be part of the answer, so we find the
 * pair without extra memory.
 *
 * Time complexity:  O(n) - each pointer moves at most n steps in total
 * Space complexity: O(1) - only two indices
 */
public class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1}; // unreachable when a solution is guaranteed
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(Arrays.toString(s.twoSum(new int[]{2, 7, 11, 15}, 9)));  // [1, 2]
        System.out.println(Arrays.toString(s.twoSum(new int[]{2, 3, 4}, 6)));       // [1, 3]
        System.out.println(Arrays.toString(s.twoSum(new int[]{-1, 0}, -1)));        // [1, 2]
        System.out.println(Arrays.toString(s.twoSum(new int[]{-3, -1, 0, 4, 8}, 7)));// [2, 5]
        System.out.println(Arrays.toString(s.twoSum(new int[]{1, 1}, 2)));          // [1, 2] duplicates
    }
}
