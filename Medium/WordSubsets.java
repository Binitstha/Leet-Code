package Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// You are given two string arrays words1 and words2.

// A string b is a subset of string a if every letter in b occurs in a including multiplicity.

//     For example, "wrr" is a subset of "warrior" but is not a subset of "world".

// A string a from words1 is universal if for every string b in words2, b is a subset of a.

// Return an array of all the universal strings in words1. You may return the answer in any order.

// Example 1:

// Input: words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["e","o"]
// Output: ["facebook","google","leetcode"]

// Example 2:

// Input: words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["l","e"]
// Output: ["apple","google","leetcode"]

class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        List<String> resultSubset = new ArrayList<>();
        Map<Character, Integer> freqMap = new HashMap<>();

        for (String word2 : words2) {
            Map<Character, Integer> tempMap = new HashMap<>();

            for (char characEntry : word2.toCharArray()) {
                tempMap.put(characEntry, tempMap.getOrDefault(characEntry, 0) + 1);
            }

            for (Map.Entry<Character, Integer> string : tempMap.entrySet()) {
                char key = string.getKey();
                int value = string.getValue();

                freqMap.put(key, Math.max(freqMap.getOrDefault(key, 0), value));
            }
        }

        for (String word1 : words1) {
            if (isValid(word1, freqMap)) {
                resultSubset.add(word1);
            }
        }

        return resultSubset;
    }

    private boolean isValid(String word, Map<Character, Integer> freqMap) {
        Map<Character, Integer> wordMap = new HashMap<>();

        for (Character el : word.toCharArray()) {
            wordMap.put(el, wordMap.getOrDefault(el, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            char keyToCheck = entry.getKey();
            int valueToCheck = entry.getValue();

            if (wordMap.getOrDefault(keyToCheck, 0) < valueToCheck) {
                return false;
            }
        }
        return true;
    }
}

public class WordSubsets {
    public static void main(String[] args) {
        Solution s = new Solution();
        List<String> result = s.wordSubsets(new String[] { "amazon", "apple", "facebook", "google", "leetcode" },
                new String[] { "lo", "eo" });

        for (String string : result) {

            System.out.println(string);
        }

    }

}
