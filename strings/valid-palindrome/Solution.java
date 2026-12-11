/**
 * Valid Palindrome: given a string s, return true if it reads the same forward
 * and backward after lowercasing and removing all non-alphanumeric characters.
 *
 * Approach: two pointers from both ends. Skip non-alphanumeric characters,
 * compare the lowercase letters/digits at each pointer, and move inward.
 * No extra string is built.
 *
 * Time complexity:  O(n) - each character is visited at most once
 * Space complexity: O(1) - only two indices
 */
public class Solution {
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.isPalindrome("A man, a plan, a canal: Panama"), true);
        check(s.isPalindrome("race a car"), false);
        check(s.isPalindrome(" "), true);          // edge: only non-alphanumeric
        check(s.isPalindrome(""), true);           // edge: empty
        check(s.isPalindrome("0P"), false);        // digit vs letter
        check(s.isPalindrome("a."), true);         // single alphanumeric
        System.out.println("All tests passed");
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) throw new AssertionError("expected " + expected + " got " + actual);
    }
}
