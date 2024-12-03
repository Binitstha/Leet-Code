#include <iostream>
#include <vector>
using namespace std;

class Solution
{
private:
    vector<string> inputs;
    string prefix;

public:
    Solution(vector<string> &strs)
    {
        if (!strs.empty())
        {
            inputs = strs;
            prefix = inputs[0];
        }
    }
    ~Solution()
    {
        inputs = {};
        prefix = "";
    }

    string LCP()
    {
        if (inputs.empty())
            return "";

        for (int i = 1; i < inputs.size(); i++)
        {
            int j = 0;
            while (j < prefix.size() && j < inputs[i].size() && prefix[j] == inputs[i][j])
            {
                j++;
            }

            prefix = prefix.substr(0, j);

            if (prefix.empty())
                return "";
        }
        return prefix;
    }
};

int main()
{
    vector<string> input = {"flower", "flow", "flaw"};
    Solution l(input);
    cout << l.LCP() << endl;
}