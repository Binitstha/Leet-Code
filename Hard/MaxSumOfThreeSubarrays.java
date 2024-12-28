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
        int n = nums.length;

        // Calculate the window sum for each possible subarray of length k
        int[] windowsum = new int[n - k + 1];
        int sum = 0;

        // Calculate window sums of length k
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (i >= k - 1) {
                windowsum[i - k + 1] = sum;
                sum -= nums[i - k + 1];
            }
        }

        // Left array: Store the index of the maximum sum subarray from the left to the current index
        int[] left = new int[windowsum.length];
        int bestLeft = 0;
        for (int i = 0; i < windowsum.length; i++) {
            if (windowsum[i] > windowsum[bestLeft]) {
                bestLeft = i;
            }
            left[i] = bestLeft;
        }

        // Right array: Store the index of the maximum sum subarray from the right to the current index
        int[] right = new int[windowsum.length];
        int bestRight = windowsum.length - 1;
        for (int i = windowsum.length - 1; i >= 0; i--) {
            if (windowsum[i] >= windowsum[bestRight]) { // Use >= to prefer rightmost one in case of tie
                bestRight = i;
            }
            right[i] = bestRight;
        }

        // Now find the best combination of three subarrays
        int[] result = new int[3];
        int maxSum = 0;

        // Iterate over the middle subarray index `i` and calculate the total sum of the three subarrays
        for (int i = k; i <= windowsum.length - k; i++) {
            // Adjust the right index to avoid out of bounds access
            int r = (i + k < windowsum.length) ? right[i + k] : windowsum.length - 1;
            
            int l = left[i - 1]; // Best left index for the subarray before `i`

            int totalSum = windowsum[l] + windowsum[i] + windowsum[r];

            // Print intermediate results for debugging
            System.out.println("Checking middle subarray at index: " + i);
            System.out.println("Left index: " + l + ", Right index: " + r);
            System.out.println("Total sum: " + totalSum);

            // Update result if a higher sum is found or if it's the same but lexicographically smaller
            if (totalSum > maxSum || (totalSum == maxSum && (l < result[0] || (l == result[0] && i < result[1])))) {
                maxSum = totalSum;
                result[0] = l;
                result[1] = i;
                result[2] = r;
            }
        }

        return result;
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
