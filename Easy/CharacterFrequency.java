package Easy;

import java.util.HashMap;
import java.util.Map;

class Solution {
    char maxFrequency(String s) {
        HashMap<Character, Integer> freqTraq = new HashMap<>();
        char ans = '\0';
        int max = 0;

        for (char character : s.toCharArray()) {
            freqTraq.put(character, freqTraq.getOrDefault(character, 0) + 1);
        }

        for (Map.Entry<Character, Integer> i : freqTraq.entrySet()) {
            if (max < i.getValue()) {
                max = i.getValue();
                ans = i.getKey();
            }
        }

        return ans;
    }
}

public class CharacterFrequency {
    public static void main(String[] args) {
        Solution s = new Solution();
        char result = s.maxFrequency("helloooo");
        System.out.println(result);
    }

}
