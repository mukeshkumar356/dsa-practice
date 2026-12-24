import java.util.Arrays;

/**
 * Given an m x n board of 'X' and 'O', capture every region of 'O' that is
 * fully surrounded by 'X' by flipping it to 'X'. An 'O' region touching the
 * border (or connected to a border 'O') is NOT captured.
 *
 * Approach: reverse thinking. Instead of finding surrounded regions, mark the
 * safe ones: DFS from every border 'O', temporarily marking reachable 'O's as
 * '#'. Then sweep the board once: remaining 'O' -> 'X' (captured), '#' -> 'O'
 * (restored).
 *
 * Time complexity:  O(m * n) - each cell is visited a constant number of times
 * Space complexity: O(m * n) worst case for the recursion stack
 */
public class Solution {
    public void solve(char[][] board) {
        if (board.length == 0 || board[0].length == 0) return;
        int m = board.length, n = board[0].length;

        for (int i = 0; i < m; i++) {
            dfs(board, i, 0);
            dfs(board, i, n - 1);
        }
        for (int j = 0; j < n; j++) {
            dfs(board, 0, j);
            dfs(board, m - 1, j);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
                else if (board[i][j] == '#') board[i][j] = 'O';
            }
        }
    }

    private void dfs(char[][] b, int i, int j) {
        if (i < 0 || j < 0 || i >= b.length || j >= b[0].length || b[i][j] != 'O') return;
        b[i][j] = '#';
        dfs(b, i + 1, j);
        dfs(b, i - 1, j);
        dfs(b, i, j + 1);
        dfs(b, i, j - 1);
    }

    private static char[][] grid(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    private static boolean check(char[][] in, char[][] expected) {
        new Solution().solve(in);
        return Arrays.deepEquals(in, expected);
    }

    public static void main(String[] args) {
        // Classic: inner O region captured, bottom-border O connected region kept
        System.out.println(check(grid("XXXX", "XOOX", "XXOX", "XOXX"),
                grid("XXXX", "XXXX", "XXXX", "XOXX")));
        // Single cell
        System.out.println(check(grid("O"), grid("O")));
        // Edge: all O's touch border, nothing captured
        System.out.println(check(grid("OOO", "OOO", "OOO"), grid("OOO", "OOO", "OOO")));
        // Interior single O captured
        System.out.println(check(grid("XXX", "XOX", "XXX"), grid("XXX", "XXX", "XXX")));
    }
}
