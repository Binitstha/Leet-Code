#include <iostream>
#include <vector>
#include <unordered_set>

//* You are given a 0-indexed array of integers nums.

//* A prefix nums[0..i] is sequential if, for all 1 <= j <= i, nums[j] = nums[j - 1] + 1. In particular, the prefix consisting only of nums[0] is sequential.

//* Return the smallest integer x missing from nums such that x is greater than or equal to the sum of the longest sequential prefix.

//* Example 1:

//* Input: nums = [1,2,3,2,5]
//* Output: 6
//* Explanation: The longest sequential prefix of nums is [1,2,3] with a sum of 6. 6 is not in the array, therefore 6 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.

//* Example 2:

//* Input: nums = [3,4,5,1,12,14,13]
//* Output: 15
//* Explanation: The longest sequential prefix of nums is [3,4,5] with a sum of 12. 12, 13, and 14 belong to the array while 15 does not. Therefore 15 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.

using namespace std;

class Solution
{

public:
    int missingInteger(vector<int> &nums)
    {
        unordered_set<int> seen(nums.begin(), nums.end());

        int sum = nums[0]; //! setting first number as a sum
        for (int i = 1; i < nums.size(); i++)
        {
            if (nums[i] == nums[i - 1] + 1) //! checking the prefix sequence
            {
                sum += nums[i];
            }
            else
            {
                break; //! stop loop if sequential prefix is not found
            }
        }

        while (seen.find(sum) != seen.end()) //! iterate to check sum in nums array if found increase the sum
        {
            sum++;
        }
        return sum;
    }

    void printNums(vector<int> &numbers)
    {
        for (const auto &number : numbers)
            cout << number << "\t";
        cout << endl;
    }
};

int main()
{
    Solution s;
    vector<int> inputs = {1, 2, 3, 2, 5};
    vector<int> inputs1 = {4, 5, 6, 7, 8, 8, 9, 4, 3, 2, 7};
    vector<int> inputs2 = {3, 4, 5, 1, 12, 14, 13};
    cout << "Test cases: " << endl;
    cout << "-----------------------------------------" << endl;

    s.printNums(inputs);
    cout << "Missing integer = " << s.missingInteger(inputs) << endl
         << endl;

    s.printNums(inputs1);
    cout << "Missing integer = " << s.missingInteger(inputs1) << endl
         << endl;

    s.printNums(inputs2);
    cout << "Missing integer = " << s.missingInteger(inputs2) << endl
         << endl;
}