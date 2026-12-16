import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * N-Queens: place n queens on an n x n chessboard so that no two queens attack
 * each other (same row, column or diagonal). Return every distinct board
 * configuration, drawn with 'Q' for a queen and '.' for an empty square.
 *
 * Approach: backtracking, one queen per row. For each row try every column;
 * a column is safe if no earlier queen shares its column, its "/" diagonal
 * (row + col is constant) or its "\" diagonal (row - col is constant). Three
 * boolean arrays make that check O(1). Place, recurse to the next row, then
 * undo the placement. When all n rows are filled, record the board.
 *
 * Time complexity:  O(n!) - row r has at most n - r safe columns, and the
 *                    pruning cuts the tree far below n^n (plus O(n^2) per
 *                    solution to build the board)
 * Space complexity: O(n) - recursion depth and the three tracking arrays,
 *                    excluding the output
 */
public class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        int[] queenCol = new int[n];                 // queenCol[row] = column of that row's queen
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1];    // index row + col
        boolean[] diag2 = new boolean[2 * n - 1];    // index row - col + (n - 1)
        backtrack(0, n, queenCol, cols, diag1, diag2, result);
        return result;
    }

    private void backtrack(int row, int n, int[] queenCol, boolean[] cols,
                           boolean[] diag1, boolean[] diag2, List<List<String>> result) {
        if (row == n) {
            result.add(buildBoard(queenCol, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row + col;
            int d2 = row - col + n - 1;
            if (cols[col] || diag1[d1] || diag2[d2]) continue; // attacked square
            cols[col] = diag1[d1] = diag2[d2] = true;          // place queen
            queenCol[row] = col;
            backtrack(row + 1, n, queenCol, cols, diag1, diag2, result);
            cols[col] = diag1[d1] = diag2[d2] = false;         // undo
        }
    }

    private List<String> buildBoard(int[] queenCol, int n) {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[queenCol[r]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.solveNQueens(4));
        // [[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]
        System.out.println(s.solveNQueens(1));
        // [[Q]] (edge case: single square)
        System.out.println(s.solveNQueens(2));
        // [] (no solution)
        System.out.println(s.solveNQueens(3));
        // [] (no solution)
        // Known solution counts: n=6 -> 4, n=8 -> 92
        System.out.println(s.solveNQueens(6).size());
        System.out.println(s.solveNQueens(8).size());
    }
}
