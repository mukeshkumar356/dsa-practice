import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Last Stone Weight: given an array of stone weights, repeatedly smash the two
 * heaviest stones together. If they are equal both are destroyed; otherwise the
 * lighter is destroyed and the heavier shrinks by the lighter's weight.
 * Return the weight of the last remaining stone, or 0 if none remain.
 *
 * Approach: keep all stones in a max-heap. While at least two stones remain,
 * pop the two largest (y >= x); if y > x push back y - x.
 *
 * Time complexity:  O(n log n) - each of up to n smashes does O(log n) heap work
 * Space complexity: O(n) for the heap
 */
public class Solution {

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) heap.offer(s);
        while (heap.size() > 1) {
            int y = heap.poll(); // heaviest
            int x = heap.poll(); // second heaviest
            if (y > x) heap.offer(y - x);
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}), 1);
        check(s.lastStoneWeight(new int[]{1}), 1);          // single stone
        check(s.lastStoneWeight(new int[]{3, 3}), 0);       // all destroyed
        check(s.lastStoneWeight(new int[]{10, 4, 2, 10}), 2);
    }

    private static void check(int got, int want) {
        System.out.println((got == want ? "PASS " : "FAIL ") + got + " (expected " + want + ")");
    }
}
