//* Given an input string s and a pattern p, implement regular expression matching with support for '.' and '*' where:

//*     '.' Matches any single character.​​​​
//*     '*' Matches zero or more of the preceding element.

//* The matching should cover the entire input string (not partial).

//* Example 1:

//* Input: s = "aa", p = "a"
//* Output: false
//* Explanation: "a" does not match the entire string "aa".

//* Example 2:

//* Input: s = "aa", p = "a*"
//* Output: true
//* Explanation: '*' means zero or more of the preceding element, 'a'. Therefore, by repeating 'a' once, it becomes "aa".

//* Example 3:

//* Input: s = "ab", p = ".*"
//* Output: true
//* Explanation: ".*" means "zero or more (*) of any character (.)".

#include <iostream>
#include <unordered_map>

using namespace std;

class Solution
{
public:
    bool isCharMatch(char s, char p)
    {
        return s == p || p == '.';
    }

    unordered_map<string, bool> memo;

    string keyGenerator(int i, int j)
    {
        return to_string(i) + "," + to_string(j);
    };

    bool isMatchHelper(string s, string p, int i, int j)
    {
        if (j == p.size())
            return i == s.size();

        string key = keyGenerator(i, j);

        if (memo.find(key) != memo.end())
        {
            return memo[key];
        };

        bool firstMatch = i < s.size() && isCharMatch(s[i], p[j]);

        if (j + 1 < p.size() && p[j + 1] == '*')
        {
            memo[key] = (isMatchHelper(s, p, i, j + 2)) || (firstMatch && isMatchHelper(s, p, i + 1, j));
            return memo[key];
        }

        if (firstMatch)
        {
            memo[key] = isMatchHelper(s, p, i + 1, j + 1);
            return memo[key];
        }

        return false;
    };

    bool isMatch(string s, string p)
    {
        return isMatchHelper(s, p, 0, 0);
    };
};

int main()
{
    Solution s;

    cout << s.isMatch("mississippi", "mis*is*ip*.") << endl;

    return 0;
}