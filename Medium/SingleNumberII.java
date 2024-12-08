package Medium;

//* Given an integer array nums where every element appears three times except for one,which appears exactly once.Find the single element and return it.

//* You must implement a solution with a linear runtime complexity and use only constant extra space.

//* Example 1:

//* Input:nums=[2,2,3,2] Output:3

//* Example 2:

//* Input:nums=[0,1,0,1,0,1,99] Output:99

class Solution {
    public int singleNumber(int[] nums) {
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }
}

public class SingleNumberII {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] inputs = { 30000, 500, 100, 30000, 100, 30000, 100 };
        System.out.println(s.singleNumber(inputs));
    }
}
