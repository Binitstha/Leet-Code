package Medium;

//* You are given an integer array values where values[i]represents the value of the ith sightseeing spot.Two sightseeing spots i and j have a distance j-i between them.

//* The score of a pair(i<j)of sightseeing spots is values[i]+values[j]+i-j:the sum of the values of the sightseeing spots,minus the distance between them.

//* Return the maximum score of a pair of sightseeing spots.

//* Example 1:

//* Input:values=[8,1,5,2,6]Output:11 Explanation:i=0,j=2,values[i]+values[j]+i-j=8+5+0-2=11

//* Example 2:

//* Input:values=[1,2]Output:

class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int result = 0;
        int maxIValue = values[0];

        for (int j = 1; j < values.length; j++) {
            result = Math.max(result, maxIValue + values[j] - j);

            maxIValue = Math.max(maxIValue, values[j] + j);
        }
        return result;
    }
}

public class MaxScoreSightseeingPair {
    public static void main(String[] args) {
        Solution s = new Solution();

        // System.out.println(s.maxScoreSightseeingPair(new int[] { 1, 2 }));
        System.out.println(s.maxScoreSightseeingPair(new int[] { 8, 1, 5, 2 }));
    }
}
