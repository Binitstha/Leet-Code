package Medium;

//* You are given a string s of lowercase English letters and a 2D integer array shifts where shifts[i] = [starti, endi, directioni]. For every i, shift the characters in s from the index starti to the index endi (inclusive) forward if directioni = 1, or shift the characters backward if directioni = 0.

//* Shifting a character forward means replacing it with the next letter in the alphabet (wrapping around so that 'z' becomes 'a'). Similarly, shifting a character backward means replacing it with the previous letter in the alphabet (wrapping around so that 'a' becomes 'z').

//* Return the final string after all such shifts to s are applied.

//* Example 1:

//* Input: s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
//* Output: "ace"
//* Explanation: Firstly, shift the characters from index 0 to index 1 backward. Now s = "zac".
//* Secondly, shift the characters from index 1 to index 2 forward. Now s = "zbd".
//* Finally, shift the characters from index 0 to index 2 forward. Now s = "ace".

//* Example 2:

//* Input: s = "dztz", shifts = [[0,0,0],[1,1,1]]
//* Output: "catz"
//* Explanation: Firstly, shift the characters from index 0 to index 0 backward. Now s = "cztz".
//* Finally, shift the characters from index 1 to index 1 forward. Now s = "catz".

class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        char[] result = s.toCharArray();
        int[] shiftChange = new int[s.length() + 1];
        int cumulativeShift = 0;

        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int direction = shift[2];
            int change = direction == 1 ? 1 : -1;

            System.out.println(change);
            shiftChange[start] += change;
            shiftChange[end + 1] -= change;
        }

        for (int i : shiftChange) {
            System.out.println(i);
        }

        for (int i = 0; i < s.length(); i++) {
            cumulativeShift += shiftChange[i];

            int shift = (cumulativeShift % 26 + 26) % 26;
            result[i] = (char) ('a' + (result[i] - 'a' + shift) % 26);
        }

        return new String(result);
    }
}

public class ShiftingLetters {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.shiftingLetters("abc", new int[][] { { 0, 1, 0 }, { 1, 2, 1 }, { 0, 2, 1 } }));
    }
}
