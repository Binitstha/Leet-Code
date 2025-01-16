package Medium;

//*  Given two positive integers num1 and num2, find the positive integer x such that:

//*  x has the same number of set bits as num2, and
//*  The value x XOR num1 is minimal.
//*  Note that XOR is the bitwise XOR operation.

//*  Return the integer x. The test cases are generated such that x is uniquely determined.

//*  The number of set bits of an integer is the number of 1's in its binary representation.

//*  Example 1:

//*  Input: num1 = 3, num2 = 5
//*  Output: 3
//*  Explanation:
//*  The binary representations of num1 and num2 are 0011 and 0101, respectively.
//*  The integer 3 has the same number of set bits as num2, and the value 3 XOR 3 = 0 is minimal.
//*  Example 2:

//*  Input: num1 = 1, num2 = 12
//*  Output: 3
//*  Explanation:
//*  The binary representations of num1 and num2 are 0001 and 1100, respectively.
//*  The integer 3 has the same number of set bits as num2, and the value 3 XOR 1 = 2 is minimal.

class Solution {
    public int minimizeXor(int num1, int num2) {
        int setBitsNum2 = Integer.bitCount(num2);
        int x = 0;

        System.out.println("Set bits in num2: " + setBitsNum2);

        for (int i = 31; i >= 0 && setBitsNum2 > 0; i--) {
            if ((num1 & (1 << i)) != 0) {
                x |= (1 << i);
                setBitsNum2--;
            }
        }

        for (int i = 0; i < 32 && setBitsNum2 > 0; i++) {
            if ((x & (1 << i)) == 0) {
                x |= (1 << i);
                setBitsNum2--;
            }
        }

        return x;
    }
}

public class MinimizeXor {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minimizeXor(3, 5));
    }
}
