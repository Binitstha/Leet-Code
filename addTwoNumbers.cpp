// You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

// You may assume the two numbers do not contain any leading zero, except the number 0 itself.

#include <iostream>

using namespace std;

struct ListNode
{
    int val;                                                //! value of linked list
    ListNode *next;                                         //! next pointer of linked list
    ListNode() : val(0), next(nullptr) {};                  //! Default constructor of linked list which passes the 0 default value and null pointer
    ListNode(int x) : val(x), next(nullptr) {}              //! parameterized constructor of linked list accepting value and null pointer for next node
    ListNode(int x, ListNode *next) : val(x), next(next) {} //! parameterized constructor of linked list accepting argument of next pointer for next node
};

class Solution
{
public:
    int sum = 0;
    int carry = 0;
    ListNode *addTwoNumbers(ListNode *l1, ListNode *l2, int carry = 0) //! Default parameter of carry with 0
    {
        if (!l1 && !l2 && carry == 0) //! Base case for termination of recursion
            return nullptr;

        sum = (l1 ? l1->val : 0) + (l2 ? l2->val : 0) + carry; //! Checking l1 and l2 and adding carry from previous sum of node

        carry = sum / 10; //! Computing Value of carry ex. carry = 12/10 -> carry = 1

        ListNode *currentNode = new ListNode(sum % 10);
        currentNode->next = addTwoNumbers(l1 ? l1->next : nullptr, l2 ? l2->next : nullptr, carry); //! Recursive call for next node

        return currentNode;
    }
};

int main()
{
    ListNode node1(3); //! First linked list
    ListNode node2(4, &node1);
    ListNode node3(2, &node2);

    ListNode node4(4); //! Second linked list
    ListNode node5(6, &node4);
    ListNode node6(5, &node5);

    Solution s;
    ListNode *result = s.addTwoNumbers(&node6, &node3); //! function call with first node of 2 linked list

    while (result)
    {
        cout << result->val << "--"; //! printing value of result
        result = result->next;       //! redirecting to next of the linked list
    }
    cout << endl;
}