import java.util.Arrays;

/**
 * Non-overlapping Intervals: given an array of intervals, return the minimum
 * number of intervals to remove so that the rest are non-overlapping
 * (intervals that only touch at an endpoint, e.g. [1,2] and [2,3], don't overlap).
 *
 * Approach: greedy by earliest end time. Sort by end; keep an interval if its
 * start is >= the end of the last kept interval, otherwise it overlaps and is
 * removed (the kept one ends earlier, leaving the most room for later ones).
 * This is the classic activity-selection problem: removals = n - max kept.
 *
 * Time complexity:  O(n log n) - dominated by sorting
 * Space complexity: O(1) extra (ignoring sort's internal stack)
 */
public class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        // Compare ends with Integer.compare to avoid subtraction overflow
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int removed = 0;
        int lastEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < lastEnd) {
                removed++;                 // overlaps the kept interval -> drop it
            } else {
                lastEnd = intervals[i][1]; // keep it, advance the boundary
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.eraseOverlapIntervals(new int[][]{{1,2},{2,3},{3,4},{1,3}}), 1);
        check(s.eraseOverlapIntervals(new int[][]{{1,2},{1,2},{1,2}}), 2);
        check(s.eraseOverlapIntervals(new int[][]{{1,2},{2,3}}), 0);
        check(s.eraseOverlapIntervals(new int[][]{{1,100},{11,22},{1,11},{2,12}}), 2);
        check(s.eraseOverlapIntervals(new int[][]{{-2147483646,-2147483645},{2147483646,2147483647}}), 0);
        check(s.eraseOverlapIntervals(new int[][]{{5,6}}), 0);
        System.out.println("All tests passed");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("expected " + expected + " got " + actual);
        System.out.println("OK: " + actual);
    }
}
