import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Implement Queue using Stacks: build a FIFO queue (push, pop, peek, empty)
 * using only two LIFO stacks.
 *
 * Approach: keep an "in" stack for pushes and an "out" stack for pops/peeks.
 * When out is empty and we need the front, move every element from in to out
 * (this reverses their order, so the oldest element ends on top). Each element
 * is moved at most once, so operations are amortized O(1).
 *
 * Time complexity:  amortized O(1) per operation (worst case O(n) for one transfer)
 * Space complexity: O(n) - elements are stored across the two stacks
 */
public class Solution {

    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    public void push(int x) { in.push(x); }

    public int pop() {
        shift();
        return out.pop();
    }

    public int peek() {
        shift();
        return out.peek();
    }

    public boolean empty() { return in.isEmpty() && out.isEmpty(); }

    // Refill out from in only when out is empty, preserving FIFO order.
    private void shift() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    private static void check(String name, Object got, Object expected) {
        boolean ok = got.equals(expected);
        System.out.println((ok ? "PASS " : "FAIL ") + name + " -> " + got);
        if (!ok) throw new AssertionError(name + " expected " + expected);
    }

    public static void main(String[] args) {
        Solution q = new Solution();
        check("empty initially", q.empty(), true);
        q.push(1);
        q.push(2);
        check("peek", q.peek(), 1);
        check("pop", q.pop(), 1);
        q.push(3);                       // interleaved push after a pop
        check("pop", q.pop(), 2);
        check("pop", q.pop(), 3);
        check("empty after draining", q.empty(), true);

        Solution s = new Solution();     // edge case: single element, repeated values
        s.push(7);
        s.push(7);
        check("pop dup", s.pop(), 7);
        check("not empty", s.empty(), false);
        check("peek dup", s.peek(), 7);
        System.out.println("All tests passed");
    }
}
