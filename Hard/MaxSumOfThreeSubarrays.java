package Hard;

//*  Given an integer array nums and an integer k, find three non-overlapping subarrays of length k with maximum sum and return them.

//*  Return the result as a list of indices representing the starting position of each interval (0-indexed). If there are multiple answers, return the lexicographically smallest one.

//*  Example 1:

//*  Input: nums = [1,2,1,2,6,7,5,1], k = 2
//*  Output: [0,3,5]
//*  Explanation: Subarrays [1, 2], [2, 6], [7, 5] correspond to the starting indices [0, 3, 5].
//*  We could have also taken [2, 1], but an answer of [1, 3, 5] would be lexicographically larger.

//*  Example 2:

//*  Input: nums = [1,2,1,2,1,2,1,2,1], k = 2
//*  Output: [0,2,4]

//*  Constraints:

//*      1 <= nums.length <= 2 * 104
//*      1 <= nums[i] < 216
//*      1 <= k <= floor(nums.length / 3)

class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int[] res = new int[3];
        int[] psum = new int[nums.length + 1];
        for (int i = 1; i < psum.length; i++) {
            psum[i] += psum[i - 1] + nums[i - 1];
        }

        int s1 = 0, s12 = 0, s123 = 0;
        int i11 = -1, i21 = -1, i22 = -1;
        for (int i = 0; i <= nums.length - 3 * k; i++) { // start of 1st arr

            if (s1 < psum[i + k] - psum[i]) {
                s1 = psum[i + k] - psum[i];
                i11 = i;
            }

            if (s1 + psum[i + 2 * k] - psum[i + k] > s12) {
                s12 = s1 + psum[i + 2 * k] - psum[i + k];
                i21 = i11;
                i22 = i + k;
            }

            if (s12 + psum[i + 3 * k] - psum[i + 2 * k] > s123) {
                s123 = s12 + psum[i + 3 * k] - psum[i + 2 * k];
                res[0] = i21;
                res[1] = i22;
                res[2] = i + 2 * k;
            }
        }
        return res;
    }
}

public class MaxSumOfThreeSubarrays {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 1, 2, 1, 2, 6, 7, 5, 1 };
        int k = 2;

        int[] result = s.maxSumOfThreeSubarrays(nums, k);

        for (int index : result) {
            System.out.print(index + " ");
        }
    }
}
