/**
 * Given an m x n matrix where each row is sorted ascending and the first element
 * of each row is greater than the last element of the previous row, return true
 * if target is in the matrix.
 *
 * Approach: the matrix is effectively one sorted array of length m*n laid out
 * row by row. Binary search over indices [0, m*n - 1]; index mid maps to
 * row = mid / n, col = mid % n.
 *
 * Time complexity:  O(log(m * n))
 * Space complexity: O(1)
 */
public class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) return false;
        int m = matrix.length, n = matrix[0].length;
        int lo = 0, hi = m * n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int[][][] ms = {a, a, a, {{1}}, {{1}}, {{1, 3}}, {}};
        int[] ts =       {3, 13, 60, 1, 2, 3, 5};
        boolean[] exp =  {true, false, true, true, false, true, false};
        boolean ok = true;
        for (int i = 0; i < ms.length; i++) {
            boolean got = s.searchMatrix(ms[i], ts[i]);
            System.out.println("test " + i + ": got " + got + ", expected " + exp[i]
                    + (got == exp[i] ? " OK" : " FAIL"));
            ok &= got == exp[i];
        }
        System.out.println(ok ? "ALL PASSED" : "SOME FAILED");
    }
}
