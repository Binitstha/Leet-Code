package Medium;

//* You have n boxes. You are given a binary string boxes of length n, where boxes[i] is '0' if the ith box is empty, and '1' if it contains one ball.

//* In one operation, you can move one ball from a box to an adjacent box. Box i is adjacent to box j if abs(i - j) == 1. Note that after doing so, there may be more than one ball in some boxes.

//* Return an array answer of size n, where answer[i] is the minimum number of operations needed to move all the balls to the ith box.

//* Each answer[i] is calculated considering the initial state of the boxes.

//* Example 1:

//* Input: boxes = "110"
//* Output: [1,1,3]
//* Explanation: The answer for each box is as follows:
//* 1) First box: you will have to move one ball from the second box to the first box in one operation.
//* 2) Second box: you will have to move one ball from the first box to the second box in one operation.
//* 3) Third box: you will have to move one ball from the first box to the third box in two operations, and move one ball from the second box to the third box in one operation.

//* Example 2:

//* Input: boxes = "001011"
//* Output: [11,8,5,4,3,4]

//! 1 1 0
//! Output: [1,1,3]

// !  i/j 1 2 3 
// !   1  0 1 2
// !   2  1 0 1
// !   3  2 1 0

class Solution {
    // public int[] minOperations(String boxes) {
    // int n = boxes.length();
    // int[] answer = new int[n];
    // int[][] prefixSum = new int[n][n];

    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < n; j++) {
    // prefixSum[i][j] = Math.abs(i - j);
    // }
    // }

    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < n; j++) {
    // if (i != j && boxes.charAt(j) == '1') {
    // answer[i] += prefixSum[i][j];
    // }
    // }
    // }

    // return answer;
    // }
    public int[] minOperations(String boxes) {
        int[] res = new int[boxes.length()];
        for (int i = 0, ops = 0, cnt = 0; i < boxes.length(); ++i) {
            res[i] += ops;
            cnt += boxes.charAt(i) == '1' ? 1 : 0;
            ops += cnt;
        }
        for (int i = boxes.length() - 1, ops = 0, cnt = 0; i >= 0; --i) {
            res[i] += ops;
            cnt += boxes.charAt(i) == '1' ? 1 : 0;
            ops += cnt;
        }
        return res;
    }
}

public class MinOperations {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] result = s.minOperations("001011");

        for (int i : result) {
            System.out.println(i);
        }
    }

}
