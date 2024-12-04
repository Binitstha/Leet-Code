#include <iostream>

using namespace std;

//* Example 1:

//* Input: x = 2.00000, n = 10
//* Output: 1024.00000

//* Example 2:

//* Input: x = 2.10000, n = 3
//* Output: 9.26100

//* Example 3:

//* Input: x = 2.00000, n = -2
//* Output: 0.25000
//* Explanation: 2-2 = 1/22 = 1/4 = 0.25

class Solution
{
public:
    double myPow(double x, int n)
    {
        double value = 1;
        long long exp = n;
        if (exp < 0)
        {
            x = 1 / x;
            exp = -exp;
        }

        while (exp > 0)
        {
            if (exp % 2 == 1) //! checking if the exponent is odd or not if it is odd then multiplying x
            {
                value *= x;
            }

            x *= x; //! for square
            exp /= 2;
        }
        return value;
    }
};

int main()
{
    Solution s;
    cout << s.myPow(2.00000, -2) << endl;
    cout << s.myPow(2.10000, 4) << endl;
    cout << s.myPow(2.00000, 10) << endl;
    return 0;
}