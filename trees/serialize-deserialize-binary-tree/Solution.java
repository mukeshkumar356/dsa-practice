import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Serialize and Deserialize Binary Tree: design an algorithm to convert a
 * binary tree to a string (serialize) and rebuild the exact same tree from
 * that string (deserialize).
 *
 * Approach: preorder DFS, writing "#" for every null child. The null markers
 * make the preorder sequence unambiguous, so deserialization simply consumes
 * tokens in the same order: read a token, if "#" return null, otherwise
 * create a node and recursively build its left then right subtree.
 *
 * Time complexity:  O(n) for both serialize and deserialize
 * Space complexity: O(n) for the string/tokens, plus O(h) recursion stack
 */
public class Solution {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);
        return sb.toString();
    }

    private void write(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(',');
        write(node.left, sb);
        write(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque<>();
        for (String t : data.split(",")) tokens.add(t);
        return read(tokens);
    }

    private TreeNode read(Queue<String> tokens) {
        String t = tokens.poll();
        if (t == null || t.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(t));
        node.left = read(tokens);   // same order as serialization: left first
        node.right = read(tokens);
        return node;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        //     1
        //    / \
        //   2   3
        //      / \
        //     4   5
        TreeNode t1 = new TreeNode(1);
        t1.left = new TreeNode(2);
        t1.right = new TreeNode(3);
        t1.right.left = new TreeNode(4);
        t1.right.right = new TreeNode(5);
        check(s.serialize(t1), "1,2,#,#,3,4,#,#,5,#,#,");
        check(s.serialize(s.deserialize(s.serialize(t1))), "1,2,#,#,3,4,#,#,5,#,#,");

        // Edge: empty tree
        check(s.serialize(s.deserialize(s.serialize(null))), "#,");

        // Edge: negative values and a skewed tree
        TreeNode t3 = new TreeNode(-1);
        t3.left = new TreeNode(-2);
        t3.left.left = new TreeNode(1000);
        check(s.serialize(s.deserialize(s.serialize(t3))), "-1,-2,1000,#,#,#,#,");

        // Edge: single node
        check(s.serialize(s.deserialize(s.serialize(new TreeNode(0)))), "0,#,#,");
    }

    static int n = 0;
    static void check(String got, String expected) {
        System.out.println((got.equals(expected) ? "PASS" : "FAIL")
            + " test" + (++n) + " got=" + got + " expected=" + expected);
    }
}
