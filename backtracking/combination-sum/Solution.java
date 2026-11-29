import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Given an array of distinct positive integers and a target, return all unique
 * combinations of candidates that sum to target. Each number may be used an
 * unlimited number of times; combinations differing only in order are the same.
 *
 * Approach: backtracking. Sort the candidates so we can stop early once a
 * candidate exceeds the remaining target. At each step, try every candidate
 * from index `start` onward; recurse with the SAME index (allowing reuse) and
 * a reduced remaining target. Never looking back at smaller indices ensures
 * each combination is generated in one canonical order (no permutations).
 *
 * Time complexity:  O(N^(T/M)) in the worst case, where T = target and
 *                    M = smallest candidate (the recursion tree depth is at
 *                    most T/M with up to N branches per level)
 * Space complexity: O(T/M) - recursion depth, excluding the output
 */
public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        backtrack(sorted, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, int remaining, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            if (nums[i] > remaining) break; // sorted, so all later ones are too big as well
            current.add(nums[i]);
            backtrack(nums, i, remaining - nums[i], current, result); // i, not i+1: reuse allowed
            current.remove(current.size() - 1); // undo the choice
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.combinationSum(new int[] { 2, 3, 6, 7 }, 7));
        // [[2, 2, 3], [7]]
        System.out.println(s.combinationSum(new int[] { 2, 3, 5 }, 8));
        // [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
        System.out.println(s.combinationSum(new int[] { 2 }, 1));
        // [] (edge case: impossible)
        System.out.println(s.combinationSum(new int[] { 1 }, 3));
        // [[1, 1, 1]]
    }
}
