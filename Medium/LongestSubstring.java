package Medium;

import java.util.HashMap;

//* Given a string s, find the length of the longest

//* substring
//* without repeating characters.

//* Example 1:

//* Input: s = "abcabcbb"
//* Output: 3
//* Explanation: The answer is "abc", with the length of 3.

//* Example 2:

//* Input: s = "bbbbb"
//* Output: 1
//* Explanation: The answer is "b", with the length of 1.

//* Example 3:

//* Input: s = "pwwkew"
//* Output: 3
//* Explanation: The answer is "wke", with the length of 3.
//* Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

//! binit  
//! b -> i -> n -> i -> t
//! {{b,0}, {i,1}, {n,2}, {i,3}, {t,4}}
//! result = 0, 1 ,2 ,3
//! start = 0 ,2

//! answer = 3

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int result = 0, start = 0;
        int n = s.length();

        HashMap<Character, Integer> lastSeen = new HashMap<>();

        for (int end = 0; end < n; end++) {
            char currentChar = s.charAt(end);

            if (lastSeen.containsKey(currentChar) && lastSeen.get(currentChar) >= start)
                start = lastSeen.get(currentChar) + 1;

            lastSeen.put(currentChar, end);
            result = Math.max(result, end - start + 1);
        }
        return result;
    }
}

public class LongestSubstring {
    public static void main(String[] args) {
        Solution s = new Solution();
        String input = "binit";

        System.out.println(s.lengthOfLongestSubstring(input));
    }
}
