/**
 * Remove Nth Node From End of List: given the head of a singly linked list,
 * remove the n-th node from the end and return the head.
 *
 * Approach: two pointers with a dummy head. Advance `fast` n+1 steps ahead of
 * `slow` (both start at the dummy). Then move both until `fast` falls off the
 * end; `slow` now sits just before the node to delete, so unlink slow.next.
 * The dummy node handles removing the head without a special case.
 *
 * Time complexity:  O(L) - single pass over a list of length L
 * Space complexity: O(1)
 */
public class Solution {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) { // gap of n nodes between slow and fast
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next; // skip the target node
        return dummy.next;
    }

    // ---- helpers for testing ----
    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), t = dummy;
        for (int v : vals) {
            t.next = new ListNode(v);
            t = t.next;
        }
        return dummy.next;
    }

    static String str(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(",");
        }
        return sb.append("]").toString();
    }

    static void check(String actual, String expected) {
        System.out.println(actual + (actual.equals(expected) ? "  OK" : "  FAIL expected " + expected));
        if (!actual.equals(expected)) System.exit(1);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(str(s.removeNthFromEnd(build(1, 2, 3, 4, 5), 2)), "[1,2,3,5]");
        check(str(s.removeNthFromEnd(build(1), 1)), "[]");          // single node
        check(str(s.removeNthFromEnd(build(1, 2), 1)), "[1]");      // remove tail
        check(str(s.removeNthFromEnd(build(1, 2), 2)), "[2]");      // remove head
    }
}
