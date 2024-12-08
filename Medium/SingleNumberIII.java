package Medium;
//* Given an integer array nums, in which exactly two elements appear only once and all the other elements appear exactly twice. Find the two elements that appear only once. You can return the answer in any order.

import java.util.Arrays;

//* You must write an algorithm that runs in linear runtime complexity and uses only constant extra space.

//* Example 1:

//* Input: nums = [1,2,1,3,2,5]
//* Output: [3,5]
//* Explanation:  [5, 3] is also a valid answer.

//* Example 2:

//* Input: nums = [-1,0]
//* Output: [-1,0]

//* Example 3:

//* Input: nums = [0,1]
//* Output: [1,0]

class Solution {
    public int[] singleNumber(int[] nums) {
        int xorAll = 0;

        for (int num : nums) {
            xorAll ^= num;
        }

        int distinguishingBit = xorAll & -xorAll;
        int unique1 = 0;
        int unique2 = 0;

        for (int i : nums) {
            if ((i & distinguishingBit) == 0) {
                unique1 ^= i;
            } else {
                unique2 ^= i;
            }
        }

        return new int[] { unique1, unique2 };
    }
}

public class SingleNumberIII {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] inputs = { 1, 2, 1, 3, 2, 5 };
        System.out.println(Arrays.toString(s.singleNumber(inputs)));
    }

}