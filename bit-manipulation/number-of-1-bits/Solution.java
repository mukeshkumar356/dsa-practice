/**
 * Return the number of '1' bits (Hamming weight) in the binary representation
 * of a 32-bit unsigned integer (passed as a Java int, treated as a bit pattern).
 *
 * Approach: Brian Kernighan's trick. n & (n - 1) clears the lowest set bit,
 * so count how many times we can do that before n becomes 0. The loop runs
 * once per set bit rather than once per bit position.
 *
 * Time complexity:  O(k) where k = number of set bits (at most 32, so O(1))
 * Space complexity: O(1)
 */
public class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // drop the lowest set bit (works for negatives too)
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] in  = {11, 128, -3, 0, -1, Integer.MIN_VALUE};
        int[] exp = {3, 1, 31, 0, 32, 1};
        boolean ok = true;
        for (int i = 0; i < in.length; i++) {
            int got = s.hammingWeight(in[i]);
            System.out.println("test " + i + ": got " + got + ", expected " + exp[i]
                    + (got == exp[i] ? " OK" : " FAIL"));
            ok &= got == exp[i];
        }
        System.out.println(ok ? "ALL PASSED" : "SOME FAILED");
    }
}
