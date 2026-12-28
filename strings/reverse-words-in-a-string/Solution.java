/**
 * Reverse Words in a String: given a string s, reverse the order of the words.
 * Words are separated by one or more spaces; the result must contain the words
 * separated by a single space, with no leading or trailing spaces.
 *
 * Approach: scan from the end of the string. Skip spaces, find the start of the
 * word that ends at the current position, append it to a StringBuilder, and
 * continue leftward. This avoids split/regex and handles extra spaces naturally.
 *
 * Time complexity:  O(n) - each character is visited a constant number of times
 * Space complexity: O(n) - the output builder (O(1) extra beyond the output)
 */
public class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') i--;   // skip spaces
            if (i < 0) break;
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') i--;   // find word start
            if (sb.length() > 0) sb.append(' ');
            sb.append(s, i + 1, end + 1);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.reverseWords("the sky is blue"), "blue is sky the");
        check(s.reverseWords("  hello world  "), "world hello");
        check(s.reverseWords("a good   example"), "example good a");
        check(s.reverseWords("   "), "");              // edge: only spaces
        check(s.reverseWords("word"), "word");         // edge: single word
        System.out.println("All tests passed");
    }

    private static void check(String actual, String expected) {
        if (!actual.equals(expected)) throw new AssertionError("expected '" + expected + "' got '" + actual + "'");
    }
}
