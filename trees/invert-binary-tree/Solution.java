import java.util.ArrayList;
import java.util.List;

/**
 * Invert Binary Tree: given the root of a binary tree, invert it (mirror it
 * left-to-right) and return its root.
 *
 * Approach: recursive DFS. Invert the left and right subtrees, then swap
 * them. A null node is the base case and is returned unchanged.
 *
 * Time complexity:  O(n) - every node is visited exactly once
 * Space complexity: O(h) - recursion stack, h = tree height (O(n) worst case,
 *                   O(log n) for a balanced tree)
 */
public class Solution {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left = invertTree(root.left);   // invert subtrees first
        TreeNode right = invertTree(root.right);
        root.left = right;                       // then swap them
        root.right = left;
        return root;
    }

    // Level-order serialization with "null" markers, used only for testing.
    static List<String> serialize(TreeNode root) {
        List<String> out = new ArrayList<>();
        List<TreeNode> q = new ArrayList<>();
        q.add(root);
        for (int i = 0; i < q.size(); i++) {
            TreeNode n = q.get(i);
            if (n == null) { out.add("null"); continue; }
            out.add(String.valueOf(n.val));
            q.add(n.left);
            q.add(n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) out.remove(out.size() - 1);
        return out;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // [4,2,7,1,3,6,9] -> [4,7,2,9,6,3,1]
        TreeNode t1 = new TreeNode(4);
        t1.left = new TreeNode(2);
        t1.right = new TreeNode(7);
        t1.left.left = new TreeNode(1);
        t1.left.right = new TreeNode(3);
        t1.right.left = new TreeNode(6);
        t1.right.right = new TreeNode(9);
        check(serialize(s.invertTree(t1)), List.of("4", "7", "2", "9", "6", "3", "1"));

        // [2,1,3] -> [2,3,1]
        TreeNode t2 = new TreeNode(2);
        t2.left = new TreeNode(1);
        t2.right = new TreeNode(3);
        check(serialize(s.invertTree(t2)), List.of("2", "3", "1"));

        // Skewed: 1 -> left 2 -> left 3 becomes right-leaning chain
        TreeNode t3 = new TreeNode(1);
        t3.left = new TreeNode(2);
        t3.left.left = new TreeNode(3);
        check(serialize(s.invertTree(t3)), List.of("1", "null", "2", "null", "3"));

        // Edge cases: single node and empty tree
        check(serialize(s.invertTree(new TreeNode(5))), List.of("5"));
        if (s.invertTree(null) != null) throw new AssertionError("null should stay null");
        System.out.println("OK null");

        System.out.println("All tests passed");
    }

    private static void check(List<String> actual, List<String> expected) {
        if (!actual.equals(expected)) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
        System.out.println("OK " + actual);
    }
}
