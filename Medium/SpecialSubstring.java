package Medium;

import java.util.HashMap;
import java.util.Map;

//* You are given a string s that consists of lowercase English letters.

//* A string is called special if it is made up of only a single character. For example, the string "abc" is not special, whereas the strings "ddd", "zz", and "f" are special.

//* Return the length of the longest special substring of s which occurs at least thrice, or -1 if no special substring occurs at least thrice.

//* A substring is a contiguous non-empty sequence of characters within a string.

//* Example 1:

//* Input: s = "aaaa"
//* Output: 2
//* Explanation: The longest special substring which occurs thrice is "aa": substrings "aaaa", "aaaa", and "aaaa".
//* It can be shown that the maximum length achievable is 2.

//* Example 2:

//* Input: s = "abcdef"
//* Output: -1
//* Explanation: There exists no special substring which occurs at least thrice. Hence return -1.

//* Example 3:

//* Input: s = "abcaba"
//* Output: 1
//* Explanation: The longest special substring which occurs thrice is "a": substrings "abcaba", "abcaba", and "abcaba".
//* It can be shown that the maximum length achievable is 1.

class Solution {
    public int maximumLength(String s) {
        int result = -1;
        int n = s.length();

        HashMap<String, Integer> substringFreq = new HashMap<>();

        for (int len = 1; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                String subString = s.substring(i, i + len);
                substringFreq.put(subString, substringFreq.getOrDefault(subString, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : substringFreq.entrySet()) {
            String subString = entry.getKey();
            int frequency = entry.getValue();

            if (frequency >= 3 && isSpecial(subString)) {
                result = Math.max(result, subString.length());
            }
        }

        return result;
    }

    private boolean isSpecial(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(0)) {
                return false;
            }
        }
        return true;
    }
}

public class SpecialSubstring {
    public static void main(String[] args) {
        Solution s = new Solution();
        String input = "aaaa";
        // String input1 = "abcaba";

        System.out.println(s.maximumLength(input.toLowerCase()));
    }
}
