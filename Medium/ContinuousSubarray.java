package Medium;

import java.util.Map;
import java.util.TreeMap;

//* You are given a 0-indexed integer array nums. A subarray of nums is called continuous if:

//*     Let i, i + 1, ..., j be the indices in the subarray. Then, for each pair of indices i <= i1, i2 <= j, 0 <= |nums[i1] - nums[i2]| <= 2.

//* Return the total number of continuous subarrays.

//* A subarray is a contiguous non-empty sequence of elements within an array.

//* Example 1:

//* Input: nums = [5,4,2,4]
//* Output: 8
//* Explanation: 
//* Continuous subarray of size 1: [5], [4], [2], [4].
//* Continuous subarray of size 2: [5,4], [4,2], [2,4].
//* Continuous subarray of size 3: [4,2,4].
//* Thereare no subarrys of size 4.
//* Total continuous subarrays = 4 + 3 + 1 = 8.
//* It can be shown that there are no more continuous subarrays.

//* Example 2:

//* Input: nums = [1,2,3]
//* Output: 6
//* Explanation: 
//* Continuous subarray of size 1: [1], [2], [3].
//* Continuous subarray of size 2: [1,2], [2,3].
//* Continuous subarray of size 3: [1,2,3].
//* Total continuous subarrays = 3 + 2 + 1 = 6.

class Solution {
    public long continuousSubarrays(int[] nums) {
        long result = 0;
        int n = nums.length;
        int start = 0;

        TreeMap<Integer, Integer> numsTree = new TreeMap<>();

        for (int end = 0; end < n; end++) {
            numsTree.put(nums[end], numsTree.getOrDefault(nums[end], 0) + 1);

            
            while (numsTree.lastKey() - numsTree.firstKey() > 2) {
                numsTree.put(nums[start], numsTree.get(nums[start]) - 1);
                if (numsTree.get(nums[start]) == 0) {
                    numsTree.remove(nums[start]);
                }
                start++;
            }
            for (Map.Entry<Integer, Integer> i : numsTree.entrySet()) {
                System.out.println(i + " End = " + end + " Start = " + start);
            }
            result += (end - start + 1);
        }

        return result;
    }
}

public class ContinuousSubarray {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] input = { 5, 4, 2, 4 };

        int[] input1 = { 1, 2, 3 };
        // s.continuousSubarrays(input1);
        System.out.println(s.continuousSubarrays(input));
    }
}
