package Hard;

import java.util.HashMap;
import java.util.TreeSet;

//* You are given an integer array nums and two integers indexDiff and valueDiff.

//* Find a pair of indices (i, j) such that:

//*     i != j,
//*     abs(i - j) <= indexDiff.
//*     abs(nums[i] - nums[j]) <= valueDiff, and

//* Return true if such pair exists or false otherwise.

//* Example 1:

//* Input: nums = [1,2,3,1], indexDiff = 3, valueDiff = 0
//* Output: true
//* Explanation: We can choose (i, j) = (0, 3).
//* We satisfy the three conditions:
//* i != j --> 0 != 3
//* abs(i - j) <= indexDiff --> abs(0 - 3) <= 3
//* abs(nums[i] - nums[j]) <= valueDiff --> abs(1 - 1) <= 0

//* Example 2:

//* Input: nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3
//* Output: false
//* Explanation: After trying all the possible pairs (i, j), we cannot satisfy the three conditions, so we return false.

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {

        TreeSet<Long> numTree = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            long num = (long) nums[i];

            Long floor = numTree.floor(num + valueDiff);


            if (floor != null && floor >= num - valueDiff) {
                return true;
            }

            numTree.add(num);

            if (i >= indexDiff) {
                numTree.remove((long) nums[i - indexDiff]);
            }

        }
        return false;
    }
}

public class ContainsDuplicatesIII {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.containsNearbyAlmostDuplicate(new int[] { 1, 5, 9, 1, 5, 9 }, 2, 3));
    }
}
