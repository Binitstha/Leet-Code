package Easy;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> stringMatching(String[] words) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words.length; j++) {
                if (i != j && words[j].contains(words[i])) {
                    result.add(words[i]);
                    break;
                }
            }
        }

        return result;
    }
}

public class StringMatching {
    public static void main(String[] args) {
        Solution s = new Solution();

        List<String> result = s.stringMatching(new String[] { "leetcoder", "leetcode", "od", "hamlet", "am" });

        for (String str : result) {
            System.out.println(str);
        }
    }

}
