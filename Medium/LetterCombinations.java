package Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//* Given a string containing digits from 2-9 inclusive, return all possible letter combinations that the number could represent. Return the answer in any order.

//* A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

//* Example 1:

//* Input: digits = "23"
//* Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]

//* Example 2:

//* Input: digits = ""
//* Output: []

//* Example 3:

//* Input: digits = "2"
//* Output: ["a","b","c"]

class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }

        HashMap<Character, String> numHash = new HashMap<>();
        numHash.put('2', "abc");
        numHash.put('3', "def");
        numHash.put('4', "ghi");
        numHash.put('5', "jkl");
        numHash.put('6', "mno");
        numHash.put('7', "pqrs");
        numHash.put('8', "tuv");
        numHash.put('9', "wxyz");

        List<String> result = new ArrayList<>();
        backTracking(digits, 0, "", result, numHash);

        return result;
    }

    private void backTracking(String digits, int index, String current, List<String> result,
            HashMap<Character, String> numHash) {
        if (index == digits.length()) {
            result.add(current);
            return;
        }

        char digit = digits.charAt(index);
        String letters = numHash.get(digit);

        for (char letter : letters.toCharArray()) {
            backTracking(digits, index + 1, current + letter, result, numHash);
        }
    }
}

public class LetterCombinations {
    public static void main(String[] args) {
        Solution s = new Solution();
        s.letterCombinations("24");
    }
}
