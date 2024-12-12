package Medium;

import java.util.Arrays;

class Solution {
    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);
        int i = 0, j;
        for (j = 0; j < nums.length; ++j) {
            if (nums[j] - nums[i] > 2 * k) {
                i++;
            }
        }
        return j - i;
    }
}

public class MaximumBeauty {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] imput = { 1, 3, 6, 8, 10 };
        int k = 2;
        System.out.println(s.maximumBeauty(imput, k));
    }
}
