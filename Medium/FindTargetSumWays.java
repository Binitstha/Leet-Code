package Medium;

//* You are given an integer array nums and an integer target.

//* You want to build an expression out of nums by adding one of the symbols '+' and '-' before each integer in nums and then concatenate all the integers.

//*     For example, if nums = [2, 1], you can add a '+' before 2 and a '-' before 1 and concatenate them to build the expression "+2-1".

//* Return the number of different expressions that you can build, which evaluates to target.

//* Example 1:

//* Input: nums = [1,1,1,1,1], target = 3
//* Output: 5
//* Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
//* -1 + 1 + 1 + 1 + 1 = 3
//* +1 - 1 + 1 + 1 + 1 = 3
//* +1 + 1 - 1 + 1 + 1 = 3
//* +1 + 1 + 1 - 1 + 1 = 3
//* +1 + 1 + 1 + 1 - 1 = 3

//* Example 2:

//* Input: nums = [1], target = 1
//* Output: 1

class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        return backtrack(0, target, nums, 0);
    }

    public int backtrack(int combinations, int target, int[] nums, int index) {
        if (index == nums.length) {
            if (combinations == target)
                return 1;
            return 0;
        }

        int ways = 0;
        ways += backtrack(combinations + nums[index], target, nums, index + 1);
        ways += backtrack(combinations - nums[index], target, nums, index + 1);
        return ways;
    }
}

public class FindTargetSumWays {

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.findTargetSumWays(new int[] { 1, 1, 1, 1, 1 }, 3));
    }
}
