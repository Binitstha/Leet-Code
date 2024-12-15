package Medium;

import java.util.Arrays;

//* You are given a 0-indexed 2D integer array of events where events[i] = [startTimei, endTimei, valuei]. The ith event starts at startTimei and ends at endTimei, and if you attend this event, you will receive a value of valuei. You can choose at most two non-overlapping events to attend such that the sum of their values is maximized.

//* Return this maximum sum.

//* Note that the start time and end time is inclusive: that is, you cannot attend two events where one of them starts and the other ends at the same time. More specifically, if you attend an event with end time t, the next event must start at or after t + 1.

//* Example 1:

//* Input: events = [[1,3,2],[4,5,2],[2,4,3]]
//* Output: 4
//* Explanation: Choose the green events, 0 and 1 for a sum of 2 + 2 = 4.

//* Example 2:
//* Example 1 Diagram

//* Input: events = [[1,3,2],[4,5,2],[1,5,5]]
//* Output: 5
//* Explanation: Choose event 2 for a sum of 5.

//* Example 3:

//* Input: events = [[1,5,3],[1,5,1],[6,6,5]]
//* Output: 8
//* Explanation: Choose events 0 and 2 for a sum of 3 + 5 = 8.

class Solution {
    public int maxTwoEvents(int[][] events) {
        int result = 0;
        int n = events.length;

        Arrays.sort(events, (a, b) -> Integer.compare(a[1], b[1]));

        int[] maxValue = new int[n];
        maxValue[0] = events[0][2];

        for (int i = 1; i < n; i++) {
            maxValue[i] = Math.max(maxValue[i - 1], events[i][2]);
        }

        for (int i = 0; i < n; i++) {
            int leftIndex = binarySearch(events, i);

            if (leftIndex != -1) {
                result = Math.max(result, events[i][2] + maxValue[leftIndex]);
            } else {
                result = Math.max(result, events[i][2]);
            }
        }

        return result;
    }

    private int binarySearch(int[][] events, int currentIndex) {
        int low = 0, high = currentIndex - 1;
        int target = events[currentIndex][0];
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (events[mid][1] < target) {
                if (mid == currentIndex - 1 || events[mid + 1][1] >= target) {
                    return mid;
                }
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}

public class MaxTwoEvent {
    public static void main(String[] args) {

        Solution s = new Solution();
        System.out.println(s.maxTwoEvents(new int[][] { { 1, 3, 2 }, { 4, 5, 2 }, { 2, 4, 3 } }));
    }
}
