/**
 * Pow(x, n): compute x raised to the integer power n (n may be negative).
 *
 * Approach: recursive fast exponentiation (exponentiation by squaring).
 * pow(x, n) = pow(x, n/2)^2            if n is even
 *           = pow(x, n/2)^2 * x        if n is odd
 * Negative n: compute pow(x, |n|) and take the reciprocal. n is held in a
 * long so that |Integer.MIN_VALUE| does not overflow.
 *
 * Time complexity:  O(log |n|) - the exponent halves each call
 * Space complexity: O(log |n|) - recursion depth
 */
public class Solution {
    public double myPow(double x, int n) {
        long exp = n; // widen first: -Integer.MIN_VALUE overflows an int
        if (exp < 0) {
            return 1.0 / power(x, -exp);
        }
        return power(x, exp);
    }

    private double power(double x, long n) {
        if (n == 0) return 1.0;           // base case: x^0 = 1
        double half = power(x, n / 2);    // compute the half power once
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.myPow(2.0, 10), 1024.0);
        check(s.myPow(2.1, 3), 9.261);
        check(s.myPow(2.0, -2), 0.25);
        check(s.myPow(5.0, 0), 1.0);
        check(s.myPow(0.0, 5), 0.0);
        check(s.myPow(-2.0, 3), -8.0);
        check(s.myPow(1.0, Integer.MIN_VALUE), 1.0);
        check(s.myPow(-1.0, Integer.MIN_VALUE), 1.0);
        check(s.myPow(2.0, Integer.MIN_VALUE), 0.0);
        System.out.println("All tests passed");
    }

    private static void check(double actual, double expected) {
        if (Math.abs(actual - expected) > 1e-5) throw new AssertionError("expected " + expected + " got " + actual);
        System.out.println("OK: " + actual);
    }
}
