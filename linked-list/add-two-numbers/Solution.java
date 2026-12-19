/**
 * Add Two Numbers: two non-empty linked lists represent non-negative integers
 * with digits stored in reverse order (least significant digit first). Return
 * the sum as a linked list in the same format.
 *
 * Approach: walk both lists simultaneously like grade-school addition, adding
 * the two digits plus the carry at each position. Append (sum % 10) to the
 * result via a dummy head + tail pointer and carry sum / 10 forward. Continue
 * while either list has nodes or a carry remains.
 *
 * Time complexity:  O(max(m, n)) - one pass over the longer list
 * Space complexity: O(1) extra (the output list of max(m, n) + 1 nodes is required)
 */
public class Solution {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            tail.next = new ListNode(sum % 10);
            tail = tail.next;
            carry = sum / 10;
        }
        return dummy.next;
    }

    // ---- helpers for verification ----
    static ListNode build(int... digits) {
        ListNode dummy = new ListNode(0), t = dummy;
        for (int d : digits) {
            t.next = new ListNode(d);
            t = t.next;
        }
        return dummy.next;
    }

    static String show(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(",");
        }
        return sb.append("]").toString();
    }

    static int failures = 0;

    static void check(String name, ListNode got, String expected) {
        String g = show(got);
        boolean ok = g.equals(expected);
        if (!ok) failures++;
        System.out.println((ok ? "PASS " : "FAIL ") + name + " -> " + g + " (expected " + expected + ")");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        // 342 + 465 = 807
        check("basic", s.addTwoNumbers(build(2, 4, 3), build(5, 6, 4)), "[7,0,8]");
        // 0 + 0 = 0
        check("zeros", s.addTwoNumbers(build(0), build(0)), "[0]");
        // 9999999 + 9999 = 10009998 (different lengths, carry chain, extra final node)
        check("carry chain", s.addTwoNumbers(build(9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9)),
                "[8,9,9,9,0,0,0,1]");
        // 5 + 5 = 10 (final carry creates new node)
        check("final carry", s.addTwoNumbers(build(5), build(5)), "[0,1]");
        if (failures > 0) {
            System.out.println(failures + " test(s) failed");
            System.exit(1);
        }
        System.out.println("All tests passed");
    }
}
