/**
 * Subtree of Another Tree: given the roots of two binary trees root and
 * subRoot, return true if root contains a subtree that has exactly the same
 * structure and node values as subRoot.
 *
 * Approach: DFS over every node of root; at each node run a "same tree"
 * comparison against subRoot. An empty subRoot is trivially a subtree.
 *
 * Time complexity:  O(m * n) - for each of m nodes in root, a comparison of
 *                   up to n nodes (n = size of subRoot)
 * Space complexity: O(h) - recursion stack, h = height of root
 */
public class Solution {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) return true;   // empty tree is always a subtree
        if (root == null) return false;
        if (isSame(root, subRoot)) return true;
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    // True if the two trees are identical in structure and values.
    private boolean isSame(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.val != b.val) return false;
        return isSame(a.left, b.left) && isSame(a.right, b.right);
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // root=[3,4,5,1,2], sub=[4,1,2] -> true
        TreeNode root1 = new TreeNode(3, new TreeNode(4, new TreeNode(1), new TreeNode(2)), new TreeNode(5));
        TreeNode sub1 = new TreeNode(4, new TreeNode(1), new TreeNode(2));
        check(s.isSubtree(root1, sub1), true);

        // root=[3,4,5,1,2,null,null,null,null,0], sub=[4,1,2] -> false (extra child)
        TreeNode root2 = new TreeNode(3,
                new TreeNode(4, new TreeNode(1, new TreeNode(0), null), new TreeNode(2)),
                new TreeNode(5));
        check(s.isSubtree(root2, sub1), false);

        // Same values but different structure -> false
        TreeNode root3 = new TreeNode(1, new TreeNode(1), null);
        TreeNode sub3 = new TreeNode(1, null, new TreeNode(1));
        check(s.isSubtree(root3, sub3), false);

        // Edge cases: identical single nodes, empty subRoot, empty root
        check(s.isSubtree(new TreeNode(1), new TreeNode(1)), true);
        check(s.isSubtree(root1, null), true);
        check(s.isSubtree(null, new TreeNode(1)), false);

        System.out.println("All tests passed");
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
        System.out.println("OK " + actual);
    }
}
