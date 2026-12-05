import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Binary Tree Right Side View: given the root of a binary tree, imagine
 * standing on its right side and return the values of the nodes you can
 * see, ordered from top to bottom.
 *
 * Approach: BFS level by level. For each level, the last node dequeued is
 * the rightmost node on that level, i.e. the one visible from the right.
 *
 * Time complexity:  O(n) - every node is visited once
 * Space complexity: O(w) - queue holds at most one level (w = max width)
 */
public class Solution {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) return view;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();               // nodes on this level
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (i == size - 1) view.add(node.val); // rightmost of level
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
        }
        return view;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // Tree 1:   1
        //          / \
        //         2   3
        //          \   \
        //           5   4
        TreeNode t1 = new TreeNode(1);
        t1.left = new TreeNode(2);
        t1.right = new TreeNode(3);
        t1.left.right = new TreeNode(5);
        t1.right.right = new TreeNode(4);
        check(s.rightSideView(t1), List.of(1, 3, 4));

        // Tree 2: left-only chain 1 -> 2 -> 3 (all visible)
        TreeNode t2 = new TreeNode(1);
        t2.left = new TreeNode(2);
        t2.left.left = new TreeNode(3);
        check(s.rightSideView(t2), List.of(1, 2, 3));

        // Tree 3: deeper left subtree is exposed below the right one
        //        1
        //       / \
        //      2   3
        //     /
        //    4
        TreeNode t3 = new TreeNode(1);
        t3.left = new TreeNode(2);
        t3.right = new TreeNode(3);
        t3.left.left = new TreeNode(4);
        check(s.rightSideView(t3), List.of(1, 3, 4));

        // Edge cases: empty tree and single node
        check(s.rightSideView(null), List.of());
        check(s.rightSideView(new TreeNode(7)), List.of(7));

        System.out.println("All tests passed");
    }

    private static void check(List<Integer> actual, List<Integer> expected) {
        if (!actual.equals(expected)) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
        System.out.println("OK " + actual);
    }
}
