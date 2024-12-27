package Medium;

import java.util.ArrayList;
import java.util.List;

//* Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

//* Example 1:

//* Input: n = 3
//* Output: ["((()))","(()())","(())()","()(())","()()()"]

//* Example 2:

//* Input: n = 1
//* Output: ["()"]

//* i <= n <= 8

//!  ((())), (()()), (())(), ()(()), ()()()

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>(n);

        Backtrack(result, "", 0, 0, n);
        return result;
    }

    private void Backtrack(List<String> result, String currentString, int opening, int closing, int n) {
        if (currentString.length() == 2 * n) {
            result.add(currentString);
            return;
        }

        if (opening < n) {
            Backtrack(result, currentString + "(", opening + 1, closing, n);
        }

        if (closing < opening) {
            Backtrack(result, currentString + ")", opening, closing + 1, n);
        }
    }
}

public class GenerateParenthesis {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(
                s.generateParenthesis(3) + " Expected: [\"((()))\",\"(()())\",\"(())()\",\"()(())\",\"()()()\"]"
        );
        }

}