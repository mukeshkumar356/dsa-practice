import java.util.Arrays;

/**
 * Meeting Rooms II: given an array of meeting time intervals [start, end),
 * return the minimum number of conference rooms required.
 *
 * Approach: sort start times and end times separately, then sweep with two
 * pointers. If the next meeting starts before the earliest unfinished meeting
 * ends, we need a new room; otherwise a room is freed and reused. The maximum
 * number of simultaneously open meetings is the answer. A meeting ending at
 * time t does not conflict with one starting at t.
 *
 * Time complexity:  O(n log n) - sorting both arrays
 * Space complexity: O(n) - the two sorted arrays
 */
public class Solution {
    public int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0, maxRooms = 0, e = 0;
        for (int s = 0; s < n; s++) {
            if (starts[s] < ends[e]) {
                rooms++;               // overlaps an ongoing meeting -> new room
            } else {
                e++;                   // earliest meeting finished -> reuse its room
            }
            maxRooms = Math.max(maxRooms, rooms);
        }
        return maxRooms;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.minMeetingRooms(new int[][]{{0,30},{5,10},{15,20}}), 2);
        check(s.minMeetingRooms(new int[][]{{7,10},{2,4}}), 1);
        check(s.minMeetingRooms(new int[][]{{1,5},{5,10}}), 1);          // touching, no overlap
        check(s.minMeetingRooms(new int[][]{{1,10},{2,9},{3,8},{4,7}}), 4);
        check(s.minMeetingRooms(new int[][]{{1,2}}), 1);
        check(s.minMeetingRooms(new int[][]{}), 0);
        System.out.println("All tests passed");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("expected " + expected + " got " + actual);
        System.out.println("OK: " + actual);
    }
}
