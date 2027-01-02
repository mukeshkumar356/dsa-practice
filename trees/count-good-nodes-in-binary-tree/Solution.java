/**
 * Count Good Nodes in Binary Tree: a node X is "good" if no node on the path
 * from the root to X has a value greater than X. Return the number of good
 * nodes in the tree (the root is always good).
 *
 * Approach: DFS carrying the maximum value seen on the path so far. A node is
 * good when its value >= that maximum; then pass the updated maximum down to
 * both children.
 *
 * Time complexity:  O(n) - each node is visited once
 * Space complexity: O(h) - recursion stack, h = height of the tree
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

    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    private int dfs(TreeNode node, int maxSoFar) {
        if (node == null) return 0;
        int count = node.val >= maxSoFar ? 1 : 0;   // good if nothing larger above it
        int newMax = Math.max(maxSoFar, node.val);
        return count + dfs(node.left, newMax) + dfs(node.right, newMax);
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // [3,1,4,3,null,1,5] -> 4 (3, 4, 3, 5)
        TreeNode t1 = new TreeNode(3,
                new TreeNode(1, new TreeNode(3), null),
                new TreeNode(4, new TreeNode(1), new TreeNode(5)));
        check(s.goodNodes(t1), 4);

        // [3,3,null,4,2] -> 3 (3, 3, 4)
        TreeNode t2 = new TreeNode(3,
                new TreeNode(3, new TreeNode(4), new TreeNode(2)), null);
        check(s.goodNodes(t2), 3);

        // Single node -> 1
        check(s.goodNodes(new TreeNode(1)), 1);

        // Negative values: [-1,-2,-3] -> 1 (only root), and empty tree -> 0
        check(s.goodNodes(new TreeNode(-1, new TreeNode(-2), new TreeNode(-3))), 1);
        check(s.goodNodes(null), 0);

        System.out.println("All tests passed");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
        System.out.println("OK " + actual);
    }
}
