package Hard;

import java.util.Stack;

//* Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses
//* substring
//* .

//* Example 1:

//* Input: s = "(()"
//* Output: 2
//* Explanation: The longest valid parentheses substring is "()".

//* Example 2:

//* Input: s = ")()())"
//* Output: 4
//* Explanation: The longest valid parentheses substring is "()()".

//* Example 3:

//* Input: s = ""
//* Output: 0

//!     (()
//!    |     \
//!    |  )  \
//!    |  )  \
//!    |  (  \
//!   2|  )  \
//!   1|  (  \
//!   0|  )  \

class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int length = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == ')') {
                System.out.println(current);
                stack.pop();
                if (!stack.empty()) {
                    length = Math.max(length, i - stack.peek());
                } else {
                    stack.push(i);
                }
            } else {
                stack.push(i);
            }
        }

        return length;
    }
}

public class LongestValidParentheses {

    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.longestValidParentheses("(()))())("));
    }
}
