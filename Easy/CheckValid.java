package Easy;

import java.util.HashSet;

//* An n x n matrix is valid if every row and every column contains all the integers from 1 to n (inclusive).

//* Given an n x n integer matrix matrix, return true if the matrix is valid. Otherwise, return false.

//* Example 1:

//* Input: matrix = [[1,2,3],[3,1,2],[2,3,1]]
//* Output: true
//* Explanation: In this case, n = 3, and every row and column contains the numbers 1, 2, and 3.
//* Hence, we return true.

//* Example 2:

//* Input: matrix = [[1,1,1],[1,2,3],[1,2,3]]
//* Output: false
//* Explanation: In this case, n = 3, but the first row and the first column do not contain the numbers 2 or 3.
//* Hence, we return false.

class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;

        @SuppressWarnings("unchecked")
        HashSet<Integer>[] hashSetRowSet = new HashSet[n];
        @SuppressWarnings("unchecked")
        HashSet<Integer>[] hashSetColumSet = new HashSet[n];

        for (int i = 0; i < n; i++) {
            hashSetRowSet[i] = new HashSet<>();
            hashSetColumSet[i] = new HashSet<>();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int current = matrix[i][j];

                if (hashSetRowSet[i].contains(current) || hashSetColumSet[j].contains(current)) {
                    return false;
                } else {
                    hashSetRowSet[i].add(current);
                    hashSetColumSet[j].add(current);
                }

            }
        }
        return true;
    }
}

public class CheckValid {

    public static void main(String[] args) {
        Solution s = new Solution();

        boolean result = s.checkValid(new int[][] { { 1, 1, 1 }, { 1, 2, 3 }, { 1, 2, 3 } });
        System.out.println(result);
    }

}
