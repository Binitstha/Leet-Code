package Medium;
//* Given an integer array nums sorted in non-decreasing order, remove some duplicates in-place such that each unique element appears at most twice. The relative order of the elements should be kept the same.

//* Since it is impossible to change the length of the array in some languages, you must instead have the result be placed in the first part of the array nums. More formally, if there are k elements after removing the duplicates, then the first k elements of nums should hold the final result. It does not matter what you leave beyond the first k elements.

//* Return k after placing the final result in the first k slots of nums.

//* Do not allocate extra space for another array. You must do this by modifying the input array in-place with O(1) extra memory.

//* Custom Judge:

//* The judge will test your solution with the following code:

//* int[] nums = [...]; // Input array
//* int[] expectedNums = [...]; // The expected answer with correct length

//* int k = removeDuplicates(nums); // Calls your implementation

//* assert k == expectedNums.length;
//* for (int i = 0; i < k; i++) {
//*     assert nums[i] == expectedNums[i];
//* }

//* If all assertions pass, then your solution will be accepted.

//* Example 1:

//* Input: nums = [1,1,1,2,2,3]
//* Output: 5, nums = [1,1,2,2,3,_]
//* Explanation: Your function should return k = 5, with the first five elements of nums being 1, 1, 2, 2 and 3 respectively.
//* It does not matter what you leave beyond the returned k (hence they are underscores).

//* Example 2:

//* Input: nums = [0,0,1,1,1,1,2,3,3]
//* Output: 7, nums = [0,0,1,1,2,3,3,_,_]
//* Explanation: Your function should return k = 7, with the first seven elements of nums being 0, 0, 1, 1, 2, 3 and 3 respectively.
//* It does not matter what you leave beyond the returned k (hence they are underscores).

//! { 1, 1, 1, 2, 2, 3 }
//! { 1,  1},   repeatation = 2,   i = 1,    j=2

class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int repeatation = 1;

        for (int j = 1; j < nums.length; j++) {
            if (nums[i] == nums[j]) {
                if (repeatation < 2) {
                    i++;
                    nums[i] = nums[j];
                    repeatation++;
                }
            } else {
                i++;
                nums[i] = nums[j];
                repeatation = 1;
            }
        }

        return i + 1;
    }
}

public class RemoveDuplicateII {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] inputs = { 1, 1, 1, 2, 2, 3 };
        int k = s.removeDuplicates(inputs);

        // Printing the valid part of the array, i.e., first k elements
        System.out.println("after removing duplicate num length = " + k);
        System.out.print("Modified array: ");
        for (int i = 0; i < k; i++) {
            System.out.print(inputs[i] + " ");
        }
    }
}
