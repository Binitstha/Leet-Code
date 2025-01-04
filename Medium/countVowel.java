package Medium;

import java.util.HashSet;

//* You are given a 0-indexed array of strings words and a 2D array of integers queries.

//* Each query queries[i] = [li, ri] asks us to find the number of strings present in the range li to ri (both inclusive) of words that start and end with a vowel.

//* Return an array ans of size queries.length, where ans[i] is the answer to the ith query.

//* Note that the vowel letters are 'a', 'e', 'i', 'o', and 'u'.

//* Example 1:

//* Input: words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
//* Output: [2,3,0]
//* Explanation: The strings starting and ending with a vowel are "aba", "ece", "aa" and "e".
//* The answer to the query [0,2] is 2 (strings "aba" and "ece").
//* to query [1,4] is 3 (strings "ece", "aa", "e").
//* to query [1,1] is 0.
//* We return [2,3,0].
//* Example 2:

//* Input: words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
//* Output: [3,2,1]
//* Explanation: Every string satisfies the conditions, so we return [3,2,1].

class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int result[] = new int[queries.length];
        HashSet<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        int vowelCount[] = new int[words.length];

        // ! Precompute the number of vowels in the words
        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];
            Character start = currentWord.charAt(0);
            Character end = currentWord.charAt(currentWord.length() - 1);

            vowelCount[i] = vowels.contains(start) && vowels.contains(end) ? 1 : 0;
        }

        // ! Prefix sum of the vowel count
        int[] prefixSum = new int[words.length];
        prefixSum[0] = vowelCount[0];
        for (int i = 1; i < words.length; i++) {
            prefixSum[i] += prefixSum[i - 1] + vowelCount[i];
        }

        // ! finding the number of vowels in the range
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            if (start == 0) {
                result[i] = prefixSum[end];
            } else {
                result[i] = prefixSum[end] - prefixSum[start - 1];
            }
        }

        return result;
    }
}

public class countVowel {
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] output = s.vowelStrings(new String[] { "aba", "bcb", "ece", "aa", "e" },
                new int[][] { { 0, 2 }, { 1, 4 }, { 1, 1 } });
        for (int i = 0; i < output.length; i++) {
            System.out.println(output[i]);
        }
    }
} 