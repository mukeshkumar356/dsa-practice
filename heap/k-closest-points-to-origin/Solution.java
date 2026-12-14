import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * K Closest Points to Origin: given an array of points [x, y] and an integer k,
 * return the k points closest to the origin (0, 0) by Euclidean distance.
 * The answer may be returned in any order.
 *
 * Approach: keep a max-heap (by squared distance) capped at size k. For each
 * point, push it; if the heap grows beyond k, evict the farthest point. What
 * remains are the k closest. Squared distance avoids sqrt and preserves order;
 * long arithmetic avoids int overflow for large coordinates.
 *
 * Time complexity:  O(n log k)
 * Space complexity: O(k) for the heap
 */
public class Solution {

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (a, b) -> Long.compare(dist(b), dist(a))); // max-heap on distance
        for (int[] p : points) {
            heap.offer(p);
            if (heap.size() > k) heap.poll(); // drop the farthest
        }
        int[][] res = new int[heap.size()][];
        for (int i = 0; i < res.length; i++) res[i] = heap.poll();
        return res;
    }

    private long dist(int[] p) {
        return (long) p[0] * p[0] + (long) p[1] * p[1];
    }

    // Quick verification: results sorted for stable comparison.
    private static String run(int[][] pts, int k) {
        int[][] r = new Solution().kClosest(pts, k);
        Arrays.sort(r, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        return Arrays.deepToString(r);
    }

    public static void main(String[] args) {
        check(run(new int[][]{{1, 3}, {-2, 2}}, 1), "[[-2, 2]]");
        check(run(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2), "[[-2, 4], [3, 3]]");
        check(run(new int[][]{{0, 0}}, 1), "[[0, 0]]");                       // single point
        check(run(new int[][]{{1, 1}, {2, 2}}, 2), "[[1, 1], [2, 2]]");       // k == n
        check(run(new int[][]{{100000, 100000}, {1, 1}}, 1), "[[1, 1]]");     // large coords
    }

    private static void check(String got, String want) {
        System.out.println((got.equals(want) ? "PASS " : "FAIL ") + got + " (expected " + want + ")");
    }
}
