import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Sliding Window Maximum: given an array nums and a window size k, the window
 * moves from the far left to the far right one step at a time. Return the
 * maximum value in each window position.
 *
 * Approach: monotonic deque of indices. The deque keeps indices whose values
 * are in strictly decreasing order, so the front is always the maximum of the
 * current window. For each new index i: (1) drop the front if it has slid out
 * of the window (index <= i - k); (2) pop from the back every index whose value
 * is <= nums[i], since it can never be a maximum while nums[i] is in the window;
 * (3) push i; (4) once i >= k - 1, the front is the answer for this window.
 *
 * Time complexity:  O(n) - each index is pushed and popped at most once
 * Space complexity: O(k) - the deque holds at most k indices (output excluded)
 */
public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k <= 0) return new int[0];
        int[] result = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            // remove the index that fell out of the window
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            // remove smaller-or-equal values: they can never be the max again
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) result[i - k + 1] = nums[dq.peekFirst()];
        }
        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check(sol.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3),
                new int[]{3, 3, 5, 5, 6, 7});
        check(sol.maxSlidingWindow(new int[]{1}, 1), new int[]{1});          // single element
        check(sol.maxSlidingWindow(new int[]{1, -1}, 1), new int[]{1, -1});  // k = 1
        check(sol.maxSlidingWindow(new int[]{9, 11}, 2), new int[]{11});     // k = n
        check(sol.maxSlidingWindow(new int[]{4, 4, 4, 4}, 2), new int[]{4, 4, 4}); // duplicates
        check(sol.maxSlidingWindow(new int[]{5, 4, 3, 2, 1}, 3), new int[]{5, 4, 3}); // decreasing
        check(sol.maxSlidingWindow(new int[]{1, 2, 3, 4, 5}, 2), new int[]{2, 3, 4, 5}); // increasing
        System.out.println("All tests passed");
    }

    private static void check(int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("expected " + Arrays.toString(expected)
                    + " but got " + Arrays.toString(actual));
        }
    }
}
