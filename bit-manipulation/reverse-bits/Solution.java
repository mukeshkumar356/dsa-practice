/**
 * Reverse the bits of a given 32-bit unsigned integer (passed as a Java int,
 * treated as an unsigned bit pattern) and return the result.
 *
 * Approach: loop 32 times; each iteration shift the result left by one and
 * append the lowest bit of n (n & 1), then shift n right with the unsigned
 * shift >>> so the sign bit is not propagated.
 *
 * Time complexity:  O(1)  (exactly 32 iterations)
 * Space complexity: O(1)
 */
public class Solution {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1); // append lowest bit of n
            n >>>= 1;                         // unsigned shift: drop that bit
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] in  = {0b00000010100101000001111010011100, 0b11111111111111111111111111111101, 0, 1, -1};
        int[] exp = {0b00111001011110000010100101000000, 0b10111111111111111111111111111111, 0, Integer.MIN_VALUE, -1};
        boolean ok = true;
        for (int i = 0; i < in.length; i++) {
            int got = s.reverseBits(in[i]);
            System.out.println("test " + i + ": got " + Integer.toUnsignedString(got)
                    + ", expected " + Integer.toUnsignedString(exp[i])
                    + (got == exp[i] ? " OK" : " FAIL"));
            ok &= got == exp[i];
        }
        System.out.println(ok ? "ALL PASSED" : "SOME FAILED");
    }
}
