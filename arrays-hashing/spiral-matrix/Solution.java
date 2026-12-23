import java.util.ArrayList;
import java.util.List;

/**
 * Spiral Matrix: given an m x n matrix, return all its elements in spiral
 * order (right along the top, down the right side, left along the bottom,
 * up the left side, then repeat inward).
 *
 * Approach: maintain four boundaries (top, bottom, left, right). Walk each
 * edge of the current layer, shrink the corresponding boundary, and guard
 * the bottom and left edges with a boundary check so a single remaining
 * row or column is not traversed twice.
 *
 * Time complexity:  O(m * n) - every cell is visited exactly once
 * Space complexity: O(1) extra (excluding the output list)
 */
public class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0 || matrix[0].length == 0) return result;
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) result.add(matrix[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) result.add(matrix[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) result.add(matrix[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) result.add(matrix[i][left]);
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}),
                List.of(1, 2, 3, 6, 9, 8, 7, 4, 5));
        check(s.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}),
                List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7));
        check(s.spiralOrder(new int[][]{{1, 2, 3}}), List.of(1, 2, 3));        // edge: single row
        check(s.spiralOrder(new int[][]{{1}, {2}, {3}}), List.of(1, 2, 3));    // edge: single column
        check(s.spiralOrder(new int[][]{{7}}), List.of(7));                    // edge: 1x1
        check(s.spiralOrder(new int[][]{{1, 2}, {3, 4}, {5, 6}}), List.of(1, 2, 4, 6, 5, 3));
        System.out.println("All tests passed");
    }

    private static void check(List<Integer> actual, List<Integer> expected) {
        if (!actual.equals(expected)) throw new AssertionError("expected " + expected + " got " + actual);
    }
}
