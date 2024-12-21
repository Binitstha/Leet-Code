package Easy;

class Solution {
    public int strStr(String haystack, String needle) {
        int needleSize = needle.length();
        int index = 0;

        while (needleSize <= haystack.length()) {
            if (haystack.substring(index, needleSize).equals(needle)) {
                return index;
            }

            needleSize++;
            index++;
        }
        return -1;
    }
}

public class HayStackNeedle {
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.strStr("sadbutsad", "sad"));
    }

}
    