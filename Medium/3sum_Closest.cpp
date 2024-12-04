#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Solution
{
public:
    int threeSumClosest(vector<int> &nums, int target)
    {
        sort(nums.begin(), nums.end()); //! sorting array of numbers

        int closestSum = nums[0] + nums[1] + nums[nums.size() - 1];
        for (int i = 0; i < nums.size(); i++)
        {
            //! two pointers
            int left = i + 1;
            int right = nums.size() - 1;

            while (left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                //! checking absolute values for finding smallest difference
                if (abs(sum - target) < abs(closestSum - target))
                {
                    closestSum = sum;
                }
                //! pointer shifting to right
                else if (sum < target)
                    left++;
                //! pointer shifting to left
                else
                    right--;
            }
        }
        return closestSum;
    }
};

int main()
{
    Solution s;
    vector<int> nums = {0, 0, 0};
    vector<int> nums1 = {-1, 1, 0, 2, 4};

    cout << s.threeSumClosest(nums, 1) << endl;
    cout << s.threeSumClosest(nums1, 3) << endl;
}