import java.util.Arrays;

/**
 * Sort an Array: given an integer array, sort it in ascending order without
 * using built-in sort functions, in O(n log n) time.
 *
 * Approach: top-down merge sort. Recursively split the array in half, sort
 * each half, then merge the two sorted halves using a shared temporary buffer.
 * Merging takes the left element on ties (<=), so the sort is stable. Unlike
 * quicksort, the worst case is still O(n log n) (no bad-pivot inputs).
 *
 * Time complexity:  O(n log n) in all cases
 * Space complexity: O(n) for the buffer + O(log n) recursion stack
 */
public class Solution {

    public int[] sortArray(int[] nums) {
        int[] buf = new int[nums.length];
        mergeSort(nums, buf, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] a, int[] buf, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, buf, lo, mid);
        mergeSort(a, buf, mid + 1, hi);
        // Merge a[lo..mid] and a[mid+1..hi] through buf.
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) buf[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) buf[k++] = a[i++];
        while (j <= hi) buf[k++] = a[j++];
        System.arraycopy(buf, lo, a, lo, hi - lo + 1);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {
            {5, 2, 3, 1},
            {5, 1, 1, 2, 0, 0},
            {},
            {7},
            {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1},
            {3, 3, 3, 3},
        };
        for (int[] t : tests) {
            int[] expected = t.clone();
            Arrays.sort(expected);
            int[] got = s.sortArray(t.clone());
            System.out.println(Arrays.toString(got) + " " + (Arrays.equals(got, expected) ? "OK" : "FAIL"));
        }
        // Randomized check against the built-in sort
        java.util.Random r = new java.util.Random(1);
        for (int n = 0; n < 500; n++) {
            int[] t = new int[r.nextInt(50)];
            for (int i = 0; i < t.length; i++) t[i] = r.nextInt(21) - 10;
            int[] expected = t.clone();
            Arrays.sort(expected);
            if (!Arrays.equals(s.sortArray(t.clone()), expected)) { System.out.println("RANDOM FAIL"); return; }
        }
        System.out.println("random OK");
    }
}
