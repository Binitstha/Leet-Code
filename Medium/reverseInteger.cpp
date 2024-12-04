#include <iostream>
#include <climits>
using namespace std;

class Solution
{
public:
    int reversed = 0;
    int reverse(int x)
    {
        while (x != 0)
        {
            int remainder = x % 10;
            x /= 10;

            if (reversed > INT_MAX / 10 || (reversed == INT_MAX / 10 && remainder > 7))
                return 0;
            if (reversed < INT_MIN / 10 || (reversed == INT_MIN / 10 && remainder < -8))
                return 0;
            reversed = reversed * 10 + remainder;
        }
        return reversed;
    }
};

int main()
{
    Solution s;
    cout << s.reverse(-2143847412) << endl;
}