/**
 * Given an array nums where nums[i] is the maximum jump length from index i,
 * return the minimum number of jumps needed to reach the last index. It is
 * guaranteed that the last index is reachable.
 *
 * Approach: greedy, BFS-by-levels without a queue. Each "level" is the set of
 * indices reachable with the same number of jumps. While scanning the current
 * level (indices up to curEnd), track the farthest index reachable with one
 * more jump. When we reach curEnd, we must take another jump, so the next
 * level ends at farthest.
 *
 * Time complexity:  O(n) - single pass
 * Space complexity: O(1) - a few counters
 */
public class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int curEnd = 0;   // last index reachable with `jumps` jumps
        int farthest = 0; // last index reachable with `jumps + 1` jumps

        // No need to process the last index: we stop once we can reach it.
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == curEnd) { // finished this level, must jump again
                jumps++;
                curEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.jump(new int[] { 2, 3, 1, 1, 4 }));       // 2
        System.out.println(s.jump(new int[] { 2, 3, 0, 1, 4 }));       // 2
        System.out.println(s.jump(new int[] { 0 }));                   // 0 (edge: single element)
        System.out.println(s.jump(new int[] { 1, 1, 1, 1 }));          // 3
        System.out.println(s.jump(new int[] { 10, 1, 1, 1, 1 }));      // 1
    }
}
