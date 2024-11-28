#include <iostream>
#include <vector>

using namespace std;

struct ListNode
{
    int val;
    ListNode *next;
    ListNode() : val(0), next(nullptr) {}
    ListNode(int x) : val(x), next(nullptr) {}
    ListNode(int x, ListNode *next) : val(x), next(next) {}
};

class Solution
{
public:
    ListNode *reverselist(ListNode *head) //! reversing list
    {
        ListNode *prev = nullptr;
        ListNode *current = head;

        while (current)
        {
            ListNode *nextNode = current->next;
            current->next = prev;
            prev = current;
            current = nextNode;
        }

        return prev;
    };

    ListNode *addTwoNumbers(ListNode *l1, ListNode *l2)
    {
        int carry = 0;
        int sum = 0;
        ListNode *result = nullptr;

        l1 = reverselist(l1);
        l2 = reverselist(l2);

        while (l1 || l2 || carry)
        {
            sum = carry;

            if (l1)
            {
                sum += l1->val;
                l1 = l1->next;
            }
            if (l2)
            {
                sum += l2->val;
                l2 = l2->next;
            }
            carry = sum / 10;

            // Create a new node with the result
            ListNode *currentNode = new ListNode(sum % 10);
            currentNode->next = result;
            result = currentNode;
        }

        return (result);
    }
};

// Helper function to print the linked list
void printList(ListNode *head)
{
    while (head != nullptr)
    {
        cout << head->val << " ";
        head = head->next;
    }
    cout << endl;
}

int main()
{
    ListNode node4(3);
    ListNode node3(4, &node4);
    ListNode node2(2, &node3);
    ListNode node1(7, &node2);

    // Creating l2 = 5 -> 6 -> 4
    ListNode node7(4);
    ListNode node6(6, &node7);
    ListNode node5(5, &node6);

    Solution s;
    ListNode *result = s.addTwoNumbers(&node1, &node5);

    // Print the result: Expected 7 -> 8 -> 0 -> 7
    printList(result);

    return 0;
}
