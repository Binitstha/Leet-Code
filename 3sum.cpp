#include <iostream>
#include <algorithm>
#include <vector>
using namespace std;

//* Example 1:

//* Input: nums = [-1,0,1,2,-1,-4]
//* Output: [[-1,-1,2],[-1,0,1]]
//* Explanation:
//* nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
//* nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
//* nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
//* The distinct triplets are [-1,0,1] and [-1,-1,2].
//* Notice that the order of the output and the order of the triplets does not matter.

//* Example 2:

//* Input: nums = [0,1,1]
//* Output: []
//* Explanation: The only possible triplet does not sum up to 0.

//* Example 3:

//* Input: nums = [0,0,0]
//* Output: [[0,0,0]]
//* Explanation: The only possible triplet sums up to 0.

class Solution
{
public:
    void merge(vector<int> &nums, int first, int mid, int last)
    {

        int n1 = mid - first + 1;
        int n2 = last - mid;

        vector<int> left(n1);
        vector<int> right(n2);

        for (int i = 0; i < n1; i++)
            left[i] = nums[first + i];
        for (int j = 0; j < n2; j++)
            right[j] = nums[mid + 1 + j];

        int i = 0, j = 0, k = first;
        while (i < n1 && j < n2)
        {
            if (left[i] <= right[j])
            {
                nums[k] = left[i];
                i++;
            }
            else
            {
                nums[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < n1)
        {
            nums[k] = left[i];
            i++;
            k++;
        }

        while (j < n2)
        {
            nums[k] = right[j];
            j++;
            k++;
        }
    }

    void mergeSort(vector<int> &nums, int first, int last)
    {
        if (first < last)
        {
            int mid = first + (last - first) / 2;
            mergeSort(nums, first, mid);
            mergeSort(nums, mid + 1, last);
            merge(nums, first, mid, last);
        }
    }

    vector<vector<int>> threeSum(vector<int> &nums)
    {
        vector<vector<int>> sumArray = {};

        sort(nums.begin(), nums.end()); //! Without merge sort
        for (int i = 0; i < nums.size(); i++)
        {
            int left = i + 1;
            int right = nums.size() - 1;

            if (i > 0 && (nums[i] == nums[i - 1]))
            {
                continue;
            }

            while (left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0)
                {
                    sumArray.push_back({nums[i], nums[left], nums[right]});
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1])
                        left++;

                    while (left < right && nums[right] == nums[right + 1])
                        right--;
                }
                else if (sum < 0)
                    left++;
                else
                    right--;
            }
        }
        return sumArray;
    }

    void print(vector<int> &arr)
    {
        for (int i = 0; i < arr.size(); i++)
            cout << arr[i] << " ";
        cout << endl;
    }
};

int main()
{
    Solution s;
    vector<int> nums = {-1, 0, 1, 2, -1, -4};

    s.mergeSort(nums, 0, nums.size() - 1);

    s.print(nums);

    vector<vector<int>>
        result = s.threeSum(nums);
    for (const auto &triplet : result)
    {
        cout << "{";
        for (int num : triplet)
        {
            cout << num << ",";
        }
        cout << "}";
        cout << endl;
    }
    return 0;
}