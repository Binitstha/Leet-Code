package Easy;

//* Given a square matrix mat, return the sum of the matrix diagonals.

//* Only include the sum of all the elements on the primary diagonal and all the elements on the secondary diagonal that are not part of the primary diagonal.

//* Example 1:

//* Input: mat = [[1,2,3],
//*               [4,5,6],
//*               [7,8,9]]
//* Output: 25
//* Explanation: Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
//* Notice that element mat[1][1] = 5 is counted only once.

//* Example 2:

//* Input: mat = [[1,1,1,1],
//*               [1,1,1,1],
//*               [1,1,1,1],
//*               [1,1,1,1]]
//* Output: 8

//* Example 3:

//* Input: mat = [[5]]
//* Output: 5

//!                                          0  1  2
//!                                        0 1  2  3     
//!                                        1 4  5  6
//!                                        2 7  8  9

class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;

        int primary = 0;
        int secondary = mat.length - 1;

        while (primary <= mat.length && secondary >= 0) {
            sum += mat[primary][primary];

            if (primary != secondary) {
                sum += mat[primary][secondary];
            }

            primary++;
            secondary--;
        }

        return sum;
    }
}

public class DiagonalSum {
    public static void main(String[] args) {

        Solution s = new Solution();
        // int result = s.diagonalSum(new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9
        // } });
        // int result = s.diagonalSum(new int[][] { { 1, 1, 1, 1 }, { 1, 1, 1, 1 }, { 1,
        // 1, 1, 1 }, { 1, 1, 1, 1 }, });

        int result = s.diagonalSum(new int[][] { { 7, 3, 1, 9 },
                { 3, 4, 6, 9 },
                { 6, 9, 6, 6 },
                { 9, 5, 8, 5 } });

        System.out.println(result);
    }
}
