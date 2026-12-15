import java.util.HashMap;
import java.util.Map;

/**
 * Copy List with Random Pointer: each node has a `next` pointer and a `random`
 * pointer to any node in the list (or null). Return a deep copy of the list.
 *
 * Approach: two passes with a hash map from original node -> its clone.
 * Pass 1 creates a clone of every node. Pass 2 wires clone.next and
 * clone.random by looking up the clones of the originals' targets.
 *
 * Time complexity:  O(n) - two linear passes
 * Space complexity: O(n) - the map of clones (the copy itself is required output)
 */
public class Solution {

    static class Node {
        int val;
        Node next, random;

        Node(int val) {
            this.val = val;
        }
    }

    public Node copyRandomList(Node head) {
        Map<Node, Node> clone = new HashMap<>();
        clone.put(null, null); // lets null next/random map to null without checks
        for (Node cur = head; cur != null; cur = cur.next) {
            clone.put(cur, new Node(cur.val));
        }
        for (Node cur = head; cur != null; cur = cur.next) {
            Node c = clone.get(cur);
            c.next = clone.get(cur.next);
            c.random = clone.get(cur.random);
        }
        return clone.get(head);
    }

    // ---- helpers for testing ----
    // vals[i] is the value; rnd[i] is the index of the random target, or -1.
    static Node build(int[] vals, int[] rnd) {
        int n = vals.length;
        Node[] nodes = new Node[n];
        for (int i = 0; i < n; i++) nodes[i] = new Node(vals[i]);
        for (int i = 0; i < n; i++) {
            if (i + 1 < n) nodes[i].next = nodes[i + 1];
            if (rnd[i] >= 0) nodes[i].random = nodes[rnd[i]];
        }
        return n == 0 ? null : nodes[0];
    }

    // Serialize as [val,randomIndex] pairs; also checks no node is shared with the original.
    static String str(Node head) {
        Map<Node, Integer> idx = new HashMap<>();
        int i = 0;
        for (Node c = head; c != null; c = c.next) idx.put(c, i++);
        StringBuilder sb = new StringBuilder("[");
        for (Node c = head; c != null; c = c.next) {
            sb.append("[").append(c.val).append(",")
              .append(c.random == null ? "null" : idx.get(c.random)).append("]");
            if (c.next != null) sb.append(",");
        }
        return sb.append("]").toString();
    }

    static boolean disjoint(Node a, Node b) {
        for (Node x = a; x != null; x = x.next)
            for (Node y = b; y != null; y = y.next)
                if (x == y) return false;
        return true;
    }

    static void check(int[] vals, int[] rnd, String expected) {
        Solution s = new Solution();
        Node orig = build(vals, rnd);
        Node copy = s.copyRandomList(orig);
        String got = str(copy);
        boolean ok = got.equals(expected) && str(orig).equals(expected) && disjoint(orig, copy);
        System.out.println((ok ? "PASS " : "FAIL ") + got);
    }

    public static void main(String[] args) {
        check(new int[]{7, 13, 11, 10, 1}, new int[]{-1, 0, 4, 2, 0},
              "[[7,null],[13,0],[11,4],[10,2],[1,0]]");
        check(new int[]{1, 2}, new int[]{1, 1}, "[[1,1],[2,1]]");
        check(new int[]{3}, new int[]{0}, "[[3,0]]");           // self-random
        check(new int[]{}, new int[]{}, "[]");                    // empty list
    }
}
