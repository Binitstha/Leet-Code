package Easy;

import java.util.Stack;

// An input string is valid if:
// Open brackets must be closed by the same type of brackets.Open brackets must be closed in the correct order.Every close bracket has a corresponding open bracket of the same type.

// Example 1:
// Input:s="()"
// Output:true
// Example 2:
// Input:s="()[]{}"
// Output:true
// Example 3:
// Input:s="(]"
// Output:false
// Example 4:
// Input:s="([])"
// Output:true

class Solution {
    public boolean isValid(String s) {

        Stack<Character> charStack = new Stack<>();

        for (char character : s.toCharArray()) {
            if (character == '(' || character == '{' || character == '[') {
                charStack.push(character);
            } else {

                if (charStack.isEmpty()) {
                    return false;
                }

                char top = charStack.peek();
                if (top == '(' && character == ')' || top == '{' && character == '}'
                        || top == '[' && character == ']') {
                    charStack.pop();
                } else {
                    return false;
                }
            }

        }

        return charStack.isEmpty();
    }
}

public class validParenthesis {
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.isValid("([)"));
    }
}
