// #include <iostream>
// #include <vector>
// using namespace std;

// class Solution
// {
// public:
//     vector<string> stringMatching(vector<string> &words)
//     {
//         vector<string> result;

//         for (int i = 0; i < words.size(); i++)
//         {
//             string currentString = words[i];

//             for (int j = 0; j < words.size(); j++)
//             {
//                 string comparisionString = words[j];
//                 if (currentString != comparisionString && comparisionString.find(currentString) != string::npos)
//                 {
//                     result.push_back(currentString);
//                     break;
//                 }
//             }
//         }

//         return result;
//     }
// };

// int main()
// {
//     Solution s;
//     vector<string> input = {"mass", "as", "hero", "superhero"};
//     vector<string> result = s.stringMatching(input);

//     for (const auto &i : result)
//     {
//         cout << i << endl;
//     }
//     return 0;
// }

// Online C++ compiler to run C++ program online
#include <iostream>
#include <unordered_map>

using namespace std;

char maxFrequency(string s)
{
    char maxChar = '\0';
    int max = 0;

    unordered_map<char, int> freqTraq;

    for (int i = 0; i < s.size(); i++)
    {
        freqTraq[s[i]]++;
    }

    for (auto &entry : freqTraq)
    {
        if (max < entry.second)
        {
            max = entry.second;
            maxChar = entry.first;
        }
    }

    return maxChar;
}
int main()
{
    // Write C++ code here
    cout << maxFrequency("helloooo") << endl;

    return 0;
}