package Medium;

//* An array is considered special if every pair of its adjacent elements contains two numbers with different parity.

//* You are given an array of integer nums and a 2D integer matrix queries, where for queries[i] = [fromi, toi] your task is to check that
//* subarray
//* nums[fromi..toi] is special or not.

//* Return an array of booleans answer such that answer[i] is true if nums[fromi..toi] is special.

//* Example 1:

//* Input: nums = [3,4,1,2,6], queries = [[0,4]]

//*

//* Output: [false]

//* Explanation:

//* The subarray is [3,4,1,2,6]. 2 and 6 are both even.

//* Example 2:

//* Input: nums = [4,3,1,6], queries = [[0,2],[2,3]]

//* Output: [false,true]

//* Explanation:

//*     The subarray is [4,3,1]. 3 and 1 are both odd. So the answer to this query is false.
//*     The subarray is [1,6]. There is only one pair: (1,6) and it contains numbers with different parity. So the answer to this query is true.

//!   first crop the array according to the queries
//!   same parity = 0 1 0
//!   prefix = 0
//!
//!
//!
//!

class Solution {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;

        boolean[] result = new boolean[queries.length];
        int[] prefix = new int[n];
        int[] sameParity = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            sameParity[i] = (nums[i] % 2 == nums[i + 1] % 2) ? 1 : 0;
        }

        for (int j = 1; j < n; j++) {
            prefix[j] = prefix[j - 1] + (j - 1 < sameParity.length ? sameParity[j - 1] : 0);
            System.out.println(prefix[j]);
        }

        for (int k = 0; k < queries.length; k++) {
            int from = queries[k][0];
            int to = queries[k][1];

            result[k] = (prefix[from] - prefix[to] == 0);
        }
        return result;
    }
}

public class SpecialArrayII {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = { 4, 3, 1, 6 };
        int[][] queries = { { 0, 2 }, { 2, 3 } };

        for (boolean is : s.isArraySpecial(nums, queries)) {
            System.out.println(is);
        }
    }
}
