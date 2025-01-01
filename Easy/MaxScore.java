//*  Given a string s of zeros and ones, return the maximum score after splitting
//*  the string into two non-empty substrings (i.e. left substring and right
//*  substring).

//*  The score after splitting a string is the number of zeros in the left
//*  substring plus the number of ones in the right substring.

//*  Example 1:

//*  Input: s = "011101"
//*  Output: 5
//*  Explanation:
//*  All possible ways of splitting s into two non-empty substrings are:
//*  left = "0" and right = "11101", score = 1 + 4 = 5
//*  left = "01" and right = "1101", score = 1 + 3 = 4
//*  left = "011" and right = "101", score = 1 + 2 = 3
//*  left = "0111" and right = "01", score = 1 + 1 = 2
//*  left = "01110" and right = "1", score = 2 + 1 = 3
//*  Example 2:

//*  Input: s = "00111"
//*  Output: 5
//*  Explanation: When left = "00" and right = "111", we get the maximum score = 2
//*  + 3 = 5
//*  Example 3:

//*  Input: s = "1111"
//*  Output: 3

//*  011101 -> 5:
//* 0 11101 -> 1 + 4 = 5
//* 01 1101 -> 1 + 3 = 4
//* 011 101 -> 1 + 2 = 3
//* 0111 01 -> 1 + 1 = 2
//* 01110 1 -> 2 + 1 = 3

class Solution {
    public int maxScore(String s) {
        int result = 0;
        int left = 0;
        int right = 0;

        // ! Preifix sum of 1's
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                right++;
            }
        }

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                right--;
            } else {
                left++;
            }

            result = Math.max(result, left + right);
        }

        return result;
    }
}

public class MaxScore {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxScore("00"));
    }
}