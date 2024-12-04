#include <iostream>
#include <climits>
using namespace std;

class Solution
{
public:
    bool isPalindrome(int x)
    {
        if (x < 0 || (x % 10 == 0 && x != 0))
            return false;

        int reversedHalf = 0;

        while (x > reversedHalf)
        {
            reversedHalf = reversedHalf * 10 + x % 10;
            cout << reversedHalf << " " << x << endl;
            x /= 10;
        }

        return x == reversedHalf || x == reversedHalf / 10;
    }
};

int main()
{
    Solution s;
    cout << endl
         << (s.isPalindrome(121)
                 ? "Is Palindrom"
                 : "Is not Palindrom")
         << endl;
}
