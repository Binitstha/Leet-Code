package Medium;

//* You are given an n x n 2D matrix representing an image,rotate the image by 90 degrees(clockwise).

//* You have to rotate the image in-place,which means you have to modify the input 2D matrix directly.DO NOT allocate another 2D matrix and do the rotation.

//* Example 1:

//* Input:matrix=[[1,2,3],[4,5,6],[7,8,9]]Output:[[7,4,1],[8,5,2],[9,6,3]]

//* Example 2:

//* Input:matrix=[[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]Output:[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]

//!   i  0_1_2        0_1_2         0_1_2
//! j 0| 1 2 3     0| 1 4 7      0| 7 4 1
//!   1| 4 5 6 ->  1| 2 5 8   -> 1| 8 5 2
//!   2| 7 8 9     2| 3 6 9      2| 9 6 3

//!   i   0__1__2__3          0__1__2__3
//! j 0| 5   1  9 11      0| 15 13   2  5
//!   1| 2   4  8 10      1| 14  3   4  1
//!   2| 13  3  6  7      2| 12  6   8  9
//!   3| 15 14 12 16      3| 16  7  10 11

class Solution {
    public void rotate(int[][] matrix) {
        int size = matrix.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i < j) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }

        for (int i = 0; i < size; i++) {
            int left = 0;
            int right = size - 1;

            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }
}

public class RotateImage {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] input = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int[][] input1 = { { 5, 1, 9, 11 }, { 2, 4, 8, 10 }, { 13, 3, 6, 7 }, { 15, 14, 12, 16 } };
        s.rotate(input1);

        // System.out.println();
    }
}