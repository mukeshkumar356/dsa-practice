/**
 * Given a sorted array of unique integers that has been rotated an unknown
 * number of times, return the minimum element.
 *
 * Approach: binary search comparing nums[mid] with nums[hi]. If nums[mid] >
 * nums[hi], the minimum lies strictly right of mid (the rotation point is
 * there); otherwise the minimum is at mid or to its left, so shrink hi to mid.
 * The loop ends when lo == hi, which is the minimum.
 *
 * Time complexity:  O(log n)
 * Space complexity: O(1)
 */
public class Solution {
    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        return nums[lo];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {{3, 4, 5, 1, 2}, {4, 5, 6, 7, 0, 1, 2}, {11, 13, 15, 17},
                {1}, {2, 1}, {5, 1, 2, 3, 4}, {2, 3, 4, 5, 1}};
        int[] exp = {1, 0, 11, 1, 1, 1, 1};
        boolean ok = true;
        for (int i = 0; i < tests.length; i++) {
            int got = s.findMin(tests[i]);
            System.out.println("test " + i + ": got " + got + ", expected " + exp[i]
                    + (got == exp[i] ? " OK" : " FAIL"));
            ok &= got == exp[i];
        }
        System.out.println(ok ? "ALL PASSED" : "SOME FAILED");
    }
}
