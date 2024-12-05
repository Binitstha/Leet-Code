#include <iostream>
#include <math.h>
using namespace std;

//* Example 1:

//* Input: x = 4
//* Output: 2
//* Explanation: The square root of 4 is 2, so we return 2.

//* Example 2:

//* Input: x = 8
//* Output: 2
//* Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.

//! 1 , 8
//! 4

class Solution
{
public:
    int mySqrt(int x)
    {
        if (x == 0 || x == 1)
            return x;

        double result = 0, l = 1, r = x;

        while (r - l >= 1e-6)
        {
            result = (l + r) / 2;

            if (result * result == x)
            {
                return result;
            }
            else if (result * result > x)
            {
                r = result;
            }
            else
            {
                l = result;
            }
        }

        return r;
    }
};

int main()
{
    Solution s;
    cout << s.mySqrt(16) << endl;
}