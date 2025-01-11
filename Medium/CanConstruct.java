package Medium;

import java.util.HashMap;

//* Given a string s and an integer k, return true if you can use all the characters in s to construct k palindrome strings or false otherwise.

//* Example 1:

//* Input: s = "annabelle", k = 2
//* Output: true
//* Explanation: You can construct two palindromes using all characters in s.
//* Some possible constructions "anna" + "elble", "anbna" + "elle", "anellena" + "b"
//* Example 2:

//* Input: s = "leetcode", k = 3
//* Output: false
//* Explanation: It is impossible to construct 3 palindromes using all the characters of s.
//* Example 3:

//* Input: s = "true", k = 4
//* Output: true
//* Explanation: The only possible solution is to put each character in a separate string.

class Solution {
    public boolean canConstruct(String s, int k) {
        if (s.length() < k) {
            return false;
        }

        HashMap<Character, Integer> charHMap = new HashMap<>();

        for (char character : s.toCharArray()) {
            charHMap.put(character, charHMap.getOrDefault(character, 0) + 1);
        }

        int count = 0;
        for (int chEntry : charHMap.values()) {
            if (chEntry % 2 != 0) {
                count++;
            }
        }

        return count <= k;
    }
}

public class CanConstruct {
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.canConstruct("leetcode ", 3));

    }
}
