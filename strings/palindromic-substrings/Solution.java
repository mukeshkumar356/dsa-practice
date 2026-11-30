/**
 * Palindromic Substrings: Given a string s, return the number of palindromic
 * substrings in it. Substrings with different start/end indices count as
 * different even if they have the same characters.
 *
 * Approach: Expand around center. Every palindrome has a center: a single
 * character (odd length) or the gap between two characters (even length).
 * For each of the 2n-1 centers, expand outward while the characters match,
 * counting one palindrome per successful expansion.
 *
 * Time complexity:  O(n^2) - up to n expansions of O(n) each in the worst case
 *                   (e.g. "aaaa...")
 * Space complexity: O(1)   - only counters
 */
public class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int center = 0; center < s.length(); center++) {
            count += expand(s, center, center);     // odd-length palindromes
            count += expand(s, center, center + 1); // even-length palindromes
        }
        return count;
    }

    // Expands outward from (l, r) and returns how many palindromes were found.
    private int expand(String s, int l, int r) {
        int found = 0;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            found++;
            l--;
            r++;
        }
        return found;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check(sol.countSubstrings("abc"), 3);   // a, b, c
        check(sol.countSubstrings("aaa"), 6);   // a,a,a,aa,aa,aaa
        check(sol.countSubstrings("a"), 1);     // single char edge case
        check(sol.countSubstrings("abba"), 6);  // a,b,b,a,bb,abba
        check(sol.countSubstrings(""), 0);      // empty edge case
        System.out.println("All tests passed");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("expected " + expected + " got " + actual);
    }
}
