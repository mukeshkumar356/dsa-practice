/**
 * Valid Sudoku: determine whether a partially filled 9x9 board is valid.
 * Only filled cells ('1'-'9', '.' = empty) are checked: no digit may repeat in
 * any row, any column, or any of the nine 3x3 sub-boxes. The board need not be
 * solvable.
 *
 * Approach: single pass over all 81 cells, tracking seen digits with bitmasks:
 * one mask per row, per column, and per box (box index = (r/3)*3 + c/3).
 * If a digit's bit is already set in its row, column or box mask, the board is
 * invalid; otherwise set the bit in all three masks.
 *
 * Time complexity:  O(1) - fixed 81 cells (O(n^2) for an n x n board)
 * Space complexity: O(1) - 27 integer masks (O(n) for an n x n board)
 */
public class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') {
                    continue;
                }
                int bit = 1 << (ch - '1');
                int b = (r / 3) * 3 + c / 3;
                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[b] & bit) != 0) {
                    return false;
                }
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[b] |= bit;
            }
        }
        return true;
    }

    private static char[][] parse(String[] rows) {
        char[][] g = new char[9][];
        for (int i = 0; i < 9; i++) {
            g[i] = rows[i].toCharArray();
        }
        return g;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // Test 1: valid partially filled board -> true
        String[] valid = {
            "53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
            "7...2...6", ".6....28.", "...419..5", "....8..79"
        };
        System.out.println("valid board: " + s.isValidSudoku(parse(valid)) + " (expected true)");

        // Test 2: duplicate 8 in first column -> false
        String[] colDup = {
            "83..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
            "7...2...6", ".6....28.", "...419..5", "....8..79"
        };
        System.out.println("column duplicate: " + s.isValidSudoku(parse(colDup)) + " (expected false)");

        // Test 3: duplicate only inside a 3x3 box (rows/cols fine) -> false
        String[] boxDup = {
            "1........", ".1.......", ".........", ".........", ".........",
            ".........", ".........", ".........", "........."
        };
        System.out.println("box duplicate: " + s.isValidSudoku(parse(boxDup)) + " (expected false)");

        // Test 4 (edge): completely empty board -> true
        String[] empty = new String[9];
        java.util.Arrays.fill(empty, ".........");
        System.out.println("empty board: " + s.isValidSudoku(parse(empty)) + " (expected true)");
    }
}
