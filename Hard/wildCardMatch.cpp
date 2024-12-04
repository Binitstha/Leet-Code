//* Given an input string (s) and a pattern (p), implement wildcard pattern matching with support for '?' and '*' where:

//*     '?' Matches any single character.
//*     '*' Matches any sequence of characters (including the empty sequence).

//* The matching should cover the entire input string (not partial).

//* Example 1:

//* Input: s = "aa", p = "a"
//* Output: false
//* Explanation: "a" does not match the entire string "aa".

//* Example 2:

//* Input: s = "aa", p = "*"
//* Output: true
//* Explanation: '*' matches any sequence.

//* Example 3:

//* Input: s = "cb", p = "?a"
//* Output: false
//* Explanation: '?' matches 'c', but the second letter is 'a', which does not match 'b'.

//!         j  j  j
// !    _|_0___a___b_|
// ! i  0| T | f | f |
// ! i  a| f | T | f |
// ! i  a| f | T | f |

#include <iostream>
#include <cstring>

using namespace std;

class Solution
{
public:
    bool isMatch(string s, string p)
    {
        int n = s.length(), m = p.length();

        bool dp[n + 1][m + 1]; //! Initializing dp table
        memset(dp, false, sizeof(dp));
        dp[0][0] = true; //! setting first row true

        for (int i = 0; i <= n; i++)
        {
            for (int j = 1; j <= m; j++)
            {
                if (p[j - 1] == '*')
                    dp[i][j] = dp[i][j - 1] || (i > 0 && dp[i - 1][j]);      //! true for I = J - 1 for zero character and I-1 = j if I < 0 for one character
                else if (i > 0 && (p[j - 1] == '?' || s[i - 1] == p[j - 1])) //! Checking if char is "?" and same char
                    dp[i][j] = dp[i - 1][j - 1];
            }
        }

        return dp[n][m];
    }
};

int main()
{
    Solution s;
    cout << endl
         << (s.isMatch("mississsippi", "mis*is*ip*?") ? "Accepted" : "Rejected") << endl; // Accepted
    cout << (s.isMatch("aa", "*") ? "Accepted" : "Rejected") << endl;                     // Accepted
    cout << (s.isMatch("a", "?") ? "Accepted" : "Rejected") << endl;                      // Accepted
    cout << (s.isMatch("a", "************") ? "Accepted" : "Rejected") << endl;           // Accepted
    return 0;
}
