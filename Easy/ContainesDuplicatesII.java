package Easy;

import java.util.HashMap;

//* Given an integer array nums and an integer k, return true if there are two distinct indices i and j in the array such that nums[i] == nums[j] and abs(i - j) <= k.

//* Example 1:

//* Input: nums = [1,2,3,1], k = 3
//* Output: true

//* Example 2:

//* Input: nums = [1,0,1,1], k = 1
//* Output: true

//* Example 3:

//* Input: nums = [1,2,3,1,2,3], k = 2
//* Output: false

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> numHash = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (numHash.containsKey(nums[i])) {
                if (Math.abs(i - numHash.get(nums[i])) <= k) {
                    return true;
                }
            }
            numHash.put(nums[i], i);
        }

        return false;
    }
}

public class ContainesDuplicatesII {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] inputs = { 99, 99 };
        int k = 2;
        System.out.println(s.containsNearbyDuplicate(inputs, k));
    }
}
