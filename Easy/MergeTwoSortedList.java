package Easy;
//* You are given the heads of two sorted linked lists list1 and list2.

//* Merge the two lists into one sorted list. The list should be made by splicing together the nodes of the first two lists.

//* Return the head of the merged linked list.

//* Example 1:

//* Input: list1 = [1,2,4], list2 = [1,3,4]
//* Output: [1,1,2,3,4,4]

//* Example 2:

//* Input: list1 = [], list2 = []
//* Output: []

//* Example 3:

//* Input: list1 = [], list2 = [0]
//* Output: [0]

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    ListNode resultList = new ListNode();
    ListNode current = resultList;

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        }
        if (list2 != null) {
            current.next = list2;
        }

        return resultList.next;
    }
}

public class MergeTwoSortedList {
    public static void main(String[] args) {
        Solution s = new Solution();
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        ListNode result = s.mergeTwoLists(list1, list2);

        while (result != null) {
            System.out.println(result.val);
            result = result.next;
        }
    }
}
