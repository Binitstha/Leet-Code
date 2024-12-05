#include <iostream>
#include <vector>

using namespace std;

//* Given two integers n and k, return all possible combinations of k numbers chosen from the range [1, n].

//* You may return the answer in any order.

//* Example 1:

//* Input: n = 4, k = 2
//* Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
//* Explanation: There are 4 choose 2 = 6 total combinations.
//* Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.

//* Example 2:

//* Input: n = 1, k = 1
//* Output: [[1]]
//* Explanation: There is 1 choose 1 = 1 total combination.

//! ({}, {}, 2, 4, 1)

//! backtrack({1}, {}, 1, 2)
//! backtrack({1,2}, {}, 0, 3)
//!

//! currentCombination = {1,2}
//! result = {{1,2}}

class Solution
{
public:
    void backtrack(vector<int> &currentCombination, vector<vector<int>> &result, int limit, int n, int currentNum)
    {
        if (limit == 0)
        {
            result.push_back(currentCombination); //! add combination if limit is reached
            return;
        }

        for (int i = currentNum; i <= n; i++)
        {
            currentCombination.push_back(i); //! pushing current number in combination
            backtrack(currentCombination, result, limit - 1, n, i + 1);
            currentCombination.pop_back(); //! removes the last element for another branch exploration
        }
    }
    vector<vector<int>> combine(int n, int k)
    {
        vector<int> combination = {};
        vector<vector<int>> result;

        backtrack(combination, result, k, n, 1);
        return result;
    }
};

int main()
{
    Solution s;
    vector<vector<int>> result = s.combine(5, 2);
    for (const auto nums : result)
    {
        for (const auto num : nums)
            cout << num;
        cout << endl;
    }
    return 0;
}